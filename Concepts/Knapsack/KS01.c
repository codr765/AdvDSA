#include <stdio.h>

int ks(int W, int wt[], int val[], int n)
{
    if (n == 0 || W == 0)
    {
        return 0;
    }

    if (wt[n - 1] > W)
    {
        return ks(W, wt, val, n - 1);
    }

    int incld = val[n - 1] + ks(W - wt[n - 1], wt, val, n - 1);
    int excld = ks(W, wt, val, n - 1);

    if (incld > excld)
    {
        return incld;
    }

    return excld;
}

void main()
{
    int wt[] = {1, 3, 4, 5};
    int val[] = {1, 4, 5, 7};

    int W = 7;

    printf("%d", ks(W, wt, val, sizeof(wt) / sizeof(wt[0])));
}