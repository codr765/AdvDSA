public class LC1961 {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;

        for (String str : words) {

            for (int j = 0; j < str.length(); j++) {

                if (i >= s.length()) {
                    return false;
                }

                if (str.charAt(j) != s.charAt(i)) {
                    return false;
                }

                i++;
            }

            if (i == s.length()) {
                return true;
            }
        }

        return false;
    }
}