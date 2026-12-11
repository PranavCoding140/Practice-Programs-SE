#include<stdio.h>
int main(){
    int a=10;
    int* ptr=&a;
    printf("Address of a is: %p\n", &a);
    printf("Address stored in pointer is: %p\n",(void *)ptr);
    return 0;
}