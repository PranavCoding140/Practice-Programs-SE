//find single non repeating number in an array
#include<stdio.h>
#include<stdlib.h>
#define SIZE 15
int arr[SIZE];
int nonrep(int arr[], int n){
    int result=0;
    for(int i=0;i<n;i++){result^=arr[i];}//XORing arr[i] with itself to check repetition
    return result;
}
int main(){
    int n=sizeof(arr)/sizeof(arr[0]);
    printf("Enter the elements into the array:");
    for(int i=0;i<=SIZE;i++){
    scanf("%d", &arr[i]);}
    printf("Single non-repeating element: %d\n", nonrep(arr, n));
    return 0;
}
