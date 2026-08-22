//problem number 485
public class max_consecutive {
    public static void main(String[] args) {
        int[] nums = { 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1 };
        System.out.println(func(nums));
    }

    public static int func(int[] nums) {
        int count = 0;
        int maxx = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
                maxx = Math.max(maxx, count);
            } else {

                count = 0;
            }

        }
        return maxx;

    }
}
