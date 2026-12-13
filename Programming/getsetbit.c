/*Write a c program to get, set, clear, and toggle a bit
Given an unsigned integer n and bit position p, write 4 functions to get,set,clear and toggle bits using bitwise operations*/
#include<stdio.h>
void getbit(int n, int p){
    printf("Result of getbit:");
    printf("%d\n", (n>>p) & 1u);
}
void setbit(int n, int p){//put 1 in the place, using or function
    printf("Result of setbit:");
    printf("%d\n", n | (1u<<p));
}
void clearbit(int n, int p){//take ones complement, and add to original number
    int mask=~(1u<<p);
    printf("Result of getbit:");
    printf("%d\n", n & mask);
}
int updateBit(int n, int p, int val){//clear then set the bit
    //by left shift then or 
    int mask=~(1u<<p), d;
    n=(n&mask);
    d=n | (val<<p);
    printf("Result of updateBit is %d\n:", d);
    return d;
}
int main(){
    getbit(6,2);
    setbit(7,3);
    clearbit(10,1);
    updateBit(10,2,3);
    return 0;
}