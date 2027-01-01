package DAY1;

public class LargestProduct {
    public int largestProduct(int [] nums){
        int max = Integer.MIN_VALUE;
        int product = 1;
        for (int num : nums) {
            product = product * num;
            if (product > max) {
                max = product;
            }
            if (product < 0) {
                product = 0;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr ={-2,0,-5};
        LargestProduct larg=new LargestProduct();
        System.out.println(larg.largestProduct(arr));
    }
}
