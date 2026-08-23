//problem 53
//kadane's approach
public class maxsubarray {

    public static void main(String[] args) {
        int[] arr={1,2,3,-1,-4,6,7,8};
        System.out.println(maxSubArray(arr));
    }
    public static int maxSubArray(int[] nums) {
        int current=nums[0];
        int max=nums[0];

        for(int i=1;i<nums.length;i++){
            current=Math.max(nums[i],current+nums[i]);

            max=Math.max(max,current);
        }
    return max;
}} 
    
