//C program to check if number is a power of 2
#include<stdio.h>
#include<stdbool.h>
bool powerof2(int num){
    if(num<=0){
        return false;
    }
    else if(num%2==0){
        int res;
        while(num%2==0){
            res=num/=2;
        }
        if(res==1){printf("Number is power of 2");}
        else{printf("Number is not power of 2.");}
    }
    else{
        printf("Number is not power of 2.");
    }
    return num==1;
}
int main(){
    int num;
    printf("Enter the number:");
    scanf("%d", &num);
    powerof2(num);
    return 0;
}//conceptual error, num will never be 0, the continuous division stops at 1, hence compare res with 1, not 0
//thank you
//confused between subtraction and division, sub can return 0 as final ans, but not division :))