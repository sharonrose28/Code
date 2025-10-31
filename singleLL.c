// Online C compiler to run C program online
#include <stdio.h>
#include<stdlib.h>
struct Node{
    int data;
    struct Node *next;
};
void removeNode(struct Node* head, int pos)
{
    struct Node *temp = head;
    if(pos == 1) head = head->next;
    else {
        for(int i = 2; i < pos; i++)
        {
            if(temp->next != NULL) temp = temp->next;
        }
        temp->next = temp->next->next;
    }
}
void addNode(struct Node *head, int pos, int val)
{
    struct Node *temp = head;
    struct Node *newNode = malloc(sizeof(struct Node));
    newNode->data = val;
    if(pos == 1) 
    {
        newNode->next = head;
        head = newNode;
    }
    else
    {
        for(int i = 2; i < pos; i++)
        {
            if(temp->next != NULL) temp = temp->next;
        }
        newNode->next = temp->next;
        temp->next = newNode;
    }
}
void print(struct Node* head)
{
    struct Node *temp = head;

    while(temp != NULL)
    {
        printf("%d ", temp->data);
        temp = temp->next;
    }
}
int main() {
    // Write C code here
    struct Node *head = NULL;
    struct Node *one = malloc(sizeof(struct Node));
    struct Node *two = malloc(sizeof(struct Node));
    struct Node *three = malloc(sizeof(struct Node));
    struct Node *four = malloc(sizeof(struct Node));
    struct Node *five = malloc(sizeof(struct Node));
    
    one->data = 10;
    two->data = 20;
    three->data = 30;
    four->data = 40;
    five->data = 50;
    
    one->next = two;
    two->next = three;
    three->next = four;
    four->next = five;
    five->next = NULL;
    
    head = one;
    print(head);
    removeNode(head, 3);
    addNode(head, 2, 20);
    print(head);
    
}