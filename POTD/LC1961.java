public class LC1961 {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            if (sb.toString().equals(s)) {
                return true;
            }

            if (sb.length() >= s.length()) {
                return false;
            }
        }

        return false;

        // int i = 0;

        // for (String str : words) {

        // for (int j = 0; j < str.length(); j++) {

        // if (i >= s.length()) {
        // return false;
        // }

        // if (str.charAt(j) != s.charAt(i)) {
        // return false;
        // }

        // i++;
        // }

        // if (i == s.length()) {
        // return true;
        // }
        // }

        // return false;
    }
}