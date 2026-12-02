#include <stdio.h>

int ks(int W, int wt[], int val[], int n)
{
    int dp[100][100] = {0};

    for (int i = 1; i <= n; i++)
    {
        for (int w = 1; w <= W; w++)
        {
            if (wt[i - 1] <= w)
            {
                int incld = val[i - 1] + dp[i - 1][w - wt[i - 1]];
                int excld = dp[i - 1][w];

                dp[i][w] = (incld > excld) ? incld : excld;
            }
            else
            {
                dp[i][w] = dp[i - 1][w];
            }
        }
    }

    return dp[n][W];
}

int main()
{
    int wt[] = {1, 3, 4, 5};
    int val[] = {1, 4, 5, 7};

    int W = 7;
    int n = sizeof(wt) / sizeof(wt[0]);

    printf("%d", ks(W, wt, val, n));

    return 0;
}
