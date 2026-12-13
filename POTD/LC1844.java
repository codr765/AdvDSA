public class LC1844 {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder();
        char prev = ' ';

        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                sb.append((char) (prev + ch - '0'));
            } else {
                prev = ch;
                sb.append(prev);
            }
        }

        return sb.toString();
    }
}