import java.util.ArrayList;
import java.util.List;

public class LC3842 {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        ArrayList<Integer> lst = new ArrayList<>();

        for (int i = 0; i < 101; i++) {
            if (on[i]) {
                lst.add(i);
            }
        }

        return lst;
    }
}