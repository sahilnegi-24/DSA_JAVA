
//problem 169
import java.util.*;

public class major {

    public static void main(String[] args) {
        int[] nums = { 1, 1, 1, 1, 2, 2,2,2,2};
        System.out.println(majorityElement(nums));
    }

    public static int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {

            if (map.containsKey(i)) {
                map.put(i, map.get(i) + 1);
            } else {
                map.put(i, 1);
            }
        }
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            if (e.getValue() > nums.length / 2) {
                return e.getKey();
            }

        }
        return -1;

    }
}
