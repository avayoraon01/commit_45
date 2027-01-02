package DAY2;

import java.util.Arrays;

public class NextPermutation {
    public int[] nextPermutation(int[] nums) {
        int n = nums.length;
        int i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i = i - 1;
        }
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
        //reversing the right half
        int left = i + 1;
        int right = n - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        NextPermutation next = new NextPermutation();
        System.out.println(Arrays.toString(next.nextPermutation(arr)));
    }
}
