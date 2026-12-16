//Program to reverse an array using pointers. SEEN.
#include<stdio.h>
#define SIZE 10
void swap(int* a, int* b){
    int temp=*a;
    *a=*b;
    *b=temp;
    a++;
    b--;
}
void reverse(int *arr){
    int *ptr1=arr;
    int *ptr2=arr+SIZE-1;
    while(ptr1<ptr2){
        swap(ptr1, ptr2);
        ptr1++;
        ptr2--;
    }
}
void print(int *arr){
    int *l=arr+SIZE, *p=arr;
    printf("Array:");
    for(p=arr;p<l;p++){printf("%d", *p);}
}
int main(){
    int arr[SIZE], i;
    printf("Enter the values into the array:");
    for(i=0;i<SIZE;i++){
    scanf("%d", &arr[i]);}
    printf("Original Array:");
    print(arr);
    printf("Reversed Array:");
    reverse(arr);
    print(arr);
    return 0;}