import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MajorityElementII {
        public List<Integer> majorityElement(int[] nums) {
            List<Integer> dual = new ArrayList<>();
            int n = nums.length;
            int count1 = 0,count2=0;
            int element1 =Integer.MIN_VALUE,element2=Integer.MIN_VALUE;
            for (int num : nums) {
                if (count1 == 0 &&num!=element2) {
                    count1 = 1;
                    element1 = num;
                } else if (count2 == 0&& num!=element1) {
                    count2 = 1;
                    element2 = num;
                } else if (element1 == num) count1++;
                else if (element2 == num) count2++;
                else {
                    count1--;
                    count2--;
                }
            }
            int count3=0,count4=0;
            for (int num : nums) {
                if (element1 == num) count3++;
               else if (element2 == num) count4++;
            }
            if(count3>n/3)dual.add(element1);
            if(count4>n/3)dual.add(element2);
            return dual;
        }

    public static void main(String[] args) {
        int[] nums = {1,2,1,1,3,2};
       MajorityElementII maj=new MajorityElementII();
        System.out.println(maj.majorityElement(nums));


    }
}

