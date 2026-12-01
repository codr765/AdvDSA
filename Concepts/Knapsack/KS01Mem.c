#include <stdio.h>

int dp[100][100];

int ks(int W, int wt[], int val[], int n)
{
    // Base condition
    if (n == 0 || W == 0)
    {
        return 0;
    }

    // Check if already calculated
    if (dp[n][W] != -1)
    {
        return dp[n][W];
    }

    // If item weight is greater than capacity
    if (wt[n - 1] > W)
    {
        return dp[n][W] = ks(W, wt, val, n - 1);
    }

    // Include item
    int incld = val[n - 1] + ks(W - wt[n - 1], wt, val, n - 1);

    // Exclude item
    int excld = ks(W, wt, val, n - 1);

    // Store and return maximum
    return dp[n][W] = (incld > excld) ? incld : excld;
}

int main()
{
    int wt[] = {1, 3, 4, 5};
    int val[] = {1, 4, 5, 7};

    int W = 7;
    int n = sizeof(wt) / sizeof(wt[0]);

    // Initialize DP array with -1
    for (int i = 0; i <= n; i++)
    {
        for (int j = 0; j <= W; j++)
        {
            dp[i][j] = -1;
        }
    }

    printf("%d", ks(W, wt, val, n));

    return 0;
}