public class LC547 {
    public int findCircleNum(int[][] isConnected) {
        boolean[] visited = new boolean[isConnected.length];

        int ct = 0;

        for (int i = 0; i < isConnected.length; i++) {
            if (!visited[i]) {
                ct++;
                dfs(isConnected, visited, i);
            }
        }

        return ct;
    }

    void dfs(int[][] isConnected, boolean[] visited, int source) {
        visited[source] = true;

        for (int i = 0; i < isConnected.length; i++) {
            if (isConnected[source][i] == 1 && !visited[i]) {
                dfs(isConnected, visited, i);
            }
        }
    }
}