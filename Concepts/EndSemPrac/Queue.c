#include <stdio.h>
#define SIZE 5

int queue[SIZE];
int front = -1, rear = -1;

void enqueue(int x)
{
    if (rear == SIZE - 1)
    {
        printf("Queue is Full\n");
        return;
    }

    if (front == -1)
        front = 0;

    rear++;
    queue[rear] = x;
}

void dequeue()
{
    if (front == -1 || front > rear)
    {
        printf("Queue is Empty\n");
        return;
    }

    printf("Deleted: %d\n", queue[front]);
    front++;

    if (front > rear)
    {
        front = rear = -1;
    }
}

void peek()
{
    if (front == -1)
        printf("Queue is Empty\n");
    else
        printf("Front: %d\n", queue[front]);
}

void display()
{
    if (front == -1)
    {
        printf("Queue is Empty\n");
        return;
    }

    for (int i = front; i <= rear; i++)
    {
        printf("%d ", queue[i]);
    }
    printf("\n");
}

int main()
{
    enqueue(10);
    enqueue(20);
    enqueue(30);

    display();

    dequeue();

    peek();

    display();

    return 0;
}
