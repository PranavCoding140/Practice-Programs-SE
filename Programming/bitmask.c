//sample program to implement bitmasking in c. Use 8-bit integer to manage user permissions
#include<stdio.h>
#include<stdint.h>
#define READ_PERM (1 << 0)//places 1 at bit position 0
#define WRITE_PERM (1 << 1)//left shift by 1
#define EXEC_PERM (1 << 2)//left shift by 2
#define DELETE_PERM (1 << 3)//left shift by 3
void printBin(uint8_t num){
    for(int i=7;i>=0;i--){
        printf("%d", (num >> i) & 1);
    }
}
int main(){
    uint8_t perm=0;
    perm |= (READ_PERM | WRITE_PERM);//bitwise OR of 0001 and 0010
    printf("After setting READ & WRITE:");
    printBin(perm);
    printf("(%u)\n",perm);
    if(perm & WRITE_PERM){//bitwise AND b/w perm and WRITE_PERM,if 1 print below
        printf("Check: WRITE permission is ON.\n");
    }
    perm ^= EXEC_PERM;//bitwise XOR b/w perm and EXEC_PERM
    printf("After toggling EXEC on:");
    printBin(perm);
    printf("(%u)\n", perm);
    perm &= ~WRITE_PERM;
    printf("After clearing WRITE:");
    printBin(perm);
    printf("(%u)\n", perm);
    return 0;
}