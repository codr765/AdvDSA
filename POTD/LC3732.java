public class LC3732 {
    public long maxProduct(int[] nums) {
        long ans = 0;

        int l1 = 0;
        int l2 = l1;

        for (int i : nums) {
            if (Math.abs(i) > l1) {
                l2 = Math.abs(l1);
                l1 = Math.abs(i);
            } else if (Math.abs(i) > l2) {
                l2 = Math.abs(i);
            }
        }

        ans = Math.abs((long) l2 * l1 * 100000);

        return ans;
    }
}