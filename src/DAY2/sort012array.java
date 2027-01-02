package DAY2;


import java.util.Arrays;

public class sort012array {
    public int[] zeroOneTwo(int[] nums){
        int n=nums.length;
        int low=0,mid=0,high=n-1;
        while(mid<=high){
            if (nums[mid]==0){
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                low++;
                mid++;
            }
            else if (nums[mid]==1){
                mid++;
            }
            else{
                if (nums[mid]==2){
                    int temp=nums[mid];
                    nums[mid]=nums[high];
                    nums[high]=temp;
                    high--;
                }
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 1, 0};
        sort012array sort = new sort012array();
        System.out.println(Arrays.toString(sort.zeroOneTwo(arr)));
    }
}
