//problem number 268
import java.util.Scanner;
public class missing_number {
    public static void main(String[] args){
        
        int [] nums={1,2,3,5,6,7,8,4,0};
        System.out.println(missingNumber(nums));

        }

    public static int missingNumber(int[] nums) {
        int total=0;int total1=0;
        for(int i=0;i<nums.length;i++){
            
            total1+=nums[i];
        }
        total+=nums.length*(nums.length+1)/2;
        return total-total1;
    }
}
