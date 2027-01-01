package DAY1;

public class Majorityelement {
    static class Solution {
        public int majorityElement(int[] nums) {
            int n = nums.length;
            int count = 0;
            int element = nums[0];
            for (int i = 0; i < n; i++) {
                if (count == 0) {
                    count = 1;
                    element = nums[i];
                } else if (nums[i] == element) {
                    count++;
                } else count--;
            }
            int count1 = 0;
            for (int i = 0; i < n; i++) {
                if (nums[i] == element) count1++;
            }
            if (count1 > n / 2) {
                return element;
            }
            return -1;

        }
    }

    public static void main(String[] args) {
        int[] nums = {7, 0, 0, 1, 7, 7, 2, 7, 7};
        Solution sol = new Solution();
        System.out.println(sol.majorityElement(nums));


    }
}

