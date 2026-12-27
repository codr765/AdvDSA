public class LC3894 {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }

        if (timer == 30) {
            return "Orange";
        }

        if (timer < 30) {
            return "Invalid";
        }

        return timer <= 90 ? "Red" : "Invalid";
    }
}