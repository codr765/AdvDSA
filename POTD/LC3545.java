import java.util.Arrays;

public class LC3545 {
    public int minDeletion(String s, int k) {
        int[] frq = new int[26];
        int ct = 0;

        for (char ch : s.toCharArray()) {
            if (frq[ch - 'a'] == 0) {
                ct++;
            }

            frq[ch - 'a']++;
        }

        if (ct <= k) {
            return 0;
        }

        Arrays.sort(frq);

        int n = 0;
        int idx = 0;

        while (ct > k) {
            if (frq[idx] == 0) {
                idx++;
                continue;
            }

            n += frq[idx];
            idx++;
            ct--;
        }

        return n;
    }
}