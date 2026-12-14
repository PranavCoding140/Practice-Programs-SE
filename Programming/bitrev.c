//reverse the bits of an 8-bit number
#include<stdio.h>
#include<inttypes.h>
#include<stdint.h>
uint8_t bitrev(uint8_t a){
    uint8_t res=0;
    for(int i=0;i<8;i++){
        res<<=1;
        res |= (a & 1U);//flips the direction of all bits (in reading sense)
        a >>= 1;
    }
    printf("The number after bit reversal is %u\n", res);
    return res;
}
int main(){
    uint8_t a;
    printf("Enter the number:");
    scanf("%"SCNu8, &a); 
    bitrev(a);
    return 0;}
//what does this program do?
/*it takes the number input from the user, flips the bits and returns the flipped 
value as answer 
eg, 13 is 00001101 in binary (8-bit)
flipping (in the sense of reading direction) we get
10110000 which is 176 */