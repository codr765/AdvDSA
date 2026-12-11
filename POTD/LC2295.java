import java.util.HashMap;

public class LC2295 {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] i : operations) {
            int idxx = map.get(i[0]);
            nums[idxx] = i[1];

            map.remove(i[0]);
            map.put(i[1], idxx);
        }

        return nums;
    }
}