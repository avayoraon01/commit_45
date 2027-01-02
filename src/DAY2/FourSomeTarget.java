package DAY2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FourSomeTarget {
    public List<List<Integer>> fourSum(int[] nums,int target) {

        Arrays.sort(nums);

        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < n - 3; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n - 2; j++) {
                if (j != i + 1 && nums[j] == nums[j - 1]) {
                    continue;

                }
                int k = j + 1;
                int l = n - 1;


                while (k < l) {

                    long sum = nums[i] ;
                    sum+=nums[j];
                    sum+=nums[k];
                    sum+=nums[l];

                    if (sum == target) {

                        List<Integer> arr = Arrays.asList(
                                nums[i], nums[j], nums[k],nums[l]
                        );

                        result.add(arr);

                        k++;
                        l--;

                        while (k < l &&
                                nums[k] == nums[k - 1]) {
                            k++;
                        }

                        while (k < l &&
                                nums[l] == nums[l + 1]) {
                            l--;
                        }

                    } else if (sum < target) {

                        k++;

                    } else {

                        l--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int []arr={7,-7,1,2,14,3};
        FourSomeTarget four=new FourSomeTarget();
        System.out.println((four.fourSum(arr, 9)));
    }

}
