public class LC3964 {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] dif = new int[n];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                dif[l]++;

                if (r + 1 < n) {
                    dif[r + 1]--;
                }
            }
        }

        int sum = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            sum += dif[i];

            if (sum == 0) {
                count++;
            } else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }

        ans += (count + 2) / 3;

        return ans;
    }
}