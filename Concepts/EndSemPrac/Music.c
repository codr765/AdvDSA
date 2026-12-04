#include <stdio.h>

int fn(int m[], int d, int size, int idx)
{
    if (d == 0)
    {
        return 1;
    }

    if (idx == size || d < 0)
    {
        return 0;
    }

    if (fn(m, d - m[idx], size, idx + 1))
    {
        return 1;
    }

    if (fn(m, d, size, idx + 1))
    {
        return 1;
    }

    return 0;
}

void main()
{
    int m[] = {3, 4, 5, 6, 8};
    int d = 15;

    if (fn(m, d, 5, 0))
    {
        printf("Possible");
    }
    else
    {
        printf("Not Possible");
    }
}