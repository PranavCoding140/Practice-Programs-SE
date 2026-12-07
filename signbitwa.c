//check if 2 integers have opposite signs using bitwise operations
#include<stdio.h>
bool haveopp(int a, int b){
    if((a^b)<0){printf("They have opposite signs.");}
    else{printf("They have same sign.");}
    return a^b;}
int main(){
    int a,b;
    printf("Enter first integer:");
    scanf("%d", &a);
    printf("Enter the second integer:");
    scanf("%d", &b);
    haveopp(a,b);
    return 0;}