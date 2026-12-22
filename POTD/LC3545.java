import java.util.Arrays;

public class LC3545 {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int ct = 0;

        for (char ch : s.toCharArray()) {
            if (freq[ch - 'a'] == 0) {
                ct++;
            }

            freq[ch - 'a']++;
        }

        if (ct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int n = 0;
        int idx = 0;

        while (ct > k) {
            if (freq[idx] == 0) {
                idx++;
                continue;
            }

            n += freq[idx];
            idx++;
            ct--;
        }

        return n;
    }
}