import java.util.List;

public class LC841 {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();

        boolean[] vis = new boolean[n];

        dfs(0, rooms, vis);

        for (boolean b : vis) {
            if (!b)
                return false;
        }

        return true;
    }

    void dfs(int node, List<List<Integer>> rooms, boolean[] vis) {
        vis[node] = true;

        for (int next : rooms.get(node)) {
            if (!vis[next]) {
                dfs(next, rooms, vis);
            }
        }
    }
}