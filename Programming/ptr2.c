//sample pointers operations
#include<stdio.h>
void disparr(int *values, size_t count){
    for(size_t i=0;i<count;i++){printf("Element: %d\n", values[i]);}
}
int main(){
    int values[]={1, 2, 3, 4, 5};
    size_t count=sizeof(values)/sizeof(values[0]);
    disparr(values, count);
    long val=2147483647L;
    long *ptr=&val;
    printf("value=%ld\n", *ptr);
    printf("address=%p\n", (void *)ptr);
    int num=10;
    float value=2.5f;
    printf("Int address: %p\n", (void *)&num);
    printf("Float address: %p\n", (void *)&value);
    return 0;
}