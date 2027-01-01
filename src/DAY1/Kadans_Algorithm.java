package DAY1;

public class Kadans_Algorithm {
    public static class kadansalgorithm {
        public int MaxSubArray(int[] nums) {
            int max = Integer.MIN_VALUE;
            int sum = 0;
            for (int num : nums) {
                sum = sum + num;
                if (sum > max) {
                    max = sum;
                }
                if (sum < 0) {
                    sum = 0;
                }
            }
            return max;
        }
    }

    public static void main(String[] args) {
        int[] arr= {-2, -3, -7, -2, -10, -4};
        kadansalgorithm kas=new kadansalgorithm();
        System.out.println(kas.MaxSubArray(arr));
    }
}
