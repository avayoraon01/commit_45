#!/usr/bin/env python3
"""Fetch public takeUforward statistics and update the README safely.

This records overall TUF DSA progress and activity. It deliberately does not
claim official Commit45 completion because the public API does not expose a
verified Commit45-specific daily completion field.
"""
from __future__ import annotations

import json
import re
import sys
from datetime import datetime, timezone
from pathlib import Path

import requests

ROOT = Path(__file__).resolve().parents[1]
USERNAME = "avay_oraon"
API_BASE = "https://tuf-stats.tashif.codes"
STATS_FILE = ROOT / "progress" / "tuf-stats.json"
README_FILE = ROOT / "README.md"


def get_json(endpoint: str) -> dict:
    # The summary endpoint is /{username}; child endpoints append /stats, etc.
    url = f"{API_BASE}/{USERNAME}" + (f"/{endpoint}" if endpoint else "")
    response = requests.get(
        url,
        headers={"Accept": "application/json", "User-Agent": "commit45-progress-sync"},
        timeout=30,
    )
    response.raise_for_status()
    payload = response.json()
    if payload.get("status") != "success":
        raise RuntimeError(f"TUF API returned an unsuccessful response for {endpoint or 'summary'}: {payload}")
    data = payload.get("data")
    if not isinstance(data, dict):
        raise RuntimeError(f"Unexpected TUF API data for {endpoint or 'summary'}")
    return data


def main() -> None:
    stats = get_json("stats")
    heatmap = get_json("heatmap")
    summary = get_json("")

    # Fail closed if the API schema changes; never publish fabricated values.
    if "totalSolved" not in stats:
        raise RuntimeError(f"Unexpected stats schema: {list(stats.keys())}")
    if not isinstance(heatmap.get("dailyContributions", []), list):
        raise RuntimeError("Unexpected heatmap schema: dailyContributions is not a list")

    snapshot = {
        "platform": "takeUforward",
        "username": USERNAME,
        "fetched_at": datetime.now(timezone.utc).isoformat(),
        "total_solved": stats.get("totalSolved"),
        "total_questions": stats.get("totalQuestions"),
        "by_difficulty": stats.get("byDifficulty", {}),
        "total_active_days": summary.get("totalActiveDays", heatmap.get("totalActiveDays")),
        "total_submissions": heatmap.get("totalSubmissions"),
        "current_streak": heatmap.get("currentStreak"),
        "longest_streak": heatmap.get("longestStreak"),
        "last_active_date": heatmap.get("lastActiveDate"),
        "daily_contributions": heatmap.get("dailyContributions", []),
        "note": "General TUF DSA activity; not an official Commit45 completion count.",
    }

    STATS_FILE.parent.mkdir(parents=True, exist_ok=True)
    STATS_FILE.write_text(json.dumps(snapshot, indent=2) + "\n", encoding="utf-8")

    readme = README_FILE.read_text(encoding="utf-8")
    start = "<!-- TUF_STATS_START -->"
    end = "<!-- TUF_STATS_END -->"
    if start not in readme or end not in readme:
        raise RuntimeError("README is missing TUF stats markers; refusing to edit an unknown section.")

    block = f"""{start}
| TUF profile metric | Latest value |
|---|---:|
| Overall DSA problems solved | {snapshot['total_solved']} |
| Total questions in TUF sheet | {snapshot['total_questions'] if snapshot['total_questions'] is not None else 'Unavailable'} |
| Active days (all-time) | {snapshot['total_active_days'] if snapshot['total_active_days'] is not None else 'Unavailable'} |
| Total submissions | {snapshot['total_submissions'] if snapshot['total_submissions'] is not None else 'Unavailable'} |
| Current streak | {snapshot['current_streak'] if snapshot['current_streak'] is not None else 'Unavailable'} |
| Longest streak | {snapshot['longest_streak'] if snapshot['longest_streak'] is not None else 'Unavailable'} |
| Last active date | {snapshot['last_active_date'] or 'Unavailable'} |

_Last synced: {snapshot['fetched_at']} UTC. These are overall takeUforward DSA statistics, not verified Commit45 completion figures._
{end}"""
    readme = re.sub(re.escape(start) + r".*?" + re.escape(end), lambda _: block, readme, flags=re.S)
    README_FILE.write_text(readme, encoding="utf-8")


if __name__ == "__main__":
    try:
        main()
    except Exception as exc:
        print(f"Progress sync failed: {exc}", file=sys.stderr)
        raise
