public class KS01 {

    static int knapsack(int W, int[] wt, int[] val, int n) {

        // Base case
        if (n == 0 || W == 0) {
            return 0;
        }

        // If current item weight is greater than capacity
        if (wt[n - 1] > W) {
            return knapsack(W, wt, val, n - 1);
        }

        // Include current item
        int include = val[n - 1] + knapsack(W - wt[n - 1], wt, val, n - 1);

        // Exclude current item
        int exclude = knapsack(W, wt, val, n - 1);

        return Math.max(include, exclude);
    }

    public static void main(String[] args) {

        int[] wt = { 1, 3, 4, 5 };
        int[] val = { 1, 4, 5, 7 };

        int W = 7;

        System.out.println(knapsack(W, wt, val, wt.length));
    }
}