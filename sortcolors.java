//problem number 75        
// dutch national flag approach//
class sortcolors {
    public static void main(String[] args) {
        int[] nums={1,0,0,1,0,2,0,2,1};
        int[] res=sortColors(nums);
        for(int i:res){
            System.out.print(i +" ");
        }
    }
    public static int[] sortColors(int[] nums) {
        int st=0;int mid=0;
        int end=nums.length-1;

        while(mid<=end){
            if (nums[mid]==0){
                swap(nums,st,mid);
                st++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else if(nums[mid]==2){
                swap(nums,mid,end);
                end--;
            }
            else{
                System.out.println("wrong input");
            }
        }return nums;
        
    }
    private static void swap(int[] nums,int num1,int num2){
        int temp=nums[num1];
        nums[num1]=nums[num2];
        nums[num2]=temp;
    }
}