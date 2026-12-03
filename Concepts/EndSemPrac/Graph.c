#include <stdio.h>

int adj[20][20];
int visited[20];
int n;

// BFS using Queue
void bfs(int start)
{

    int queue[20];
    int front = 0, rear = 0;

    visited[start] = 1;
    queue[rear++] = start;

    while (front < rear)
    {

        int curr = queue[front++];

        printf("%d ", curr);

        for (int i = 0; i < n; i++)
        {

            if (adj[curr][i] == 1 && visited[i] == 0)
            {
                visited[i] = 1;
                queue[rear++] = i;
            }
        }
    }
}

// DFS using Recursion
void dfs(int start)
{

    visited[start] = 1;

    printf("%d ", start);

    for (int i = 0; i < n; i++)
    {

        if (adj[start][i] == 1 && visited[i] == 0)
        {
            dfs(i);
        }
    }
}

int main()
{

    int edges, u, v;

    printf("Enter number of vertices: ");
    scanf("%d", &n);

    printf("Enter number of edges: ");
    scanf("%d", &edges);

    // Initialize adjacency matrix
    for (int i = 0; i < n; i++)
    {
        for (int j = 0; j < n; j++)
        {
            adj[i][j] = 0;
        }
    }

    printf("Enter edges (u v):\n");

    for (int i = 0; i < edges; i++)
    {

        scanf("%d %d", &u, &v);

        adj[u][v] = 1;
        adj[v][u] = 1;
    }

    int start;

    printf("Enter starting vertex: ");
    scanf("%d", &start);

    printf("\nBFS: ");

    for (int i = 0; i < n; i++)
        visited[i] = 0;

    bfs(start);

    printf("\nDFS: ");

    for (int i = 0; i < n; i++)
        visited[i] = 0;

    dfs(start);

    return 0;
}