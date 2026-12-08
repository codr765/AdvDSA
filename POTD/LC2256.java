public class LC2256 {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;

        for (int i : nums) {
            total += i;
        }

        long left = 0;
        long curr = Long.MAX_VALUE;
        int idx = 0;

        for (int i = 0; i < nums.length; i++) {
            left += nums[i];
            total -= nums[i];

            long l = left / (i + 1);
            long r = (i == nums.length - 1) ? 0 : total / (nums.length - i - 1);

            long diff = Math.abs(l - r);

            if (diff < curr) {
                curr = diff;
                idx = i;
            }
        }

        return idx;
    }
}