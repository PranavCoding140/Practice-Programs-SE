//method 1 for binary search in java
class BinS1{
    static int binsearch(int a[], int l, int r, int x){
        while(l<=r){
            int m=(l+r)/2;
            if(a[m]==x){return m;}
            else if(a[m]>x){r=m-1;}
            else{l=m+1;}
        }
    return -1;}
    public static void main(String[] args){
        int a[]={2, 3, 4, 10, 40};
        int n=a.length;
        int x=10;
        int res=binsearch(a, 0, n-1, x);
        System.out.println("Element to be searched is:"+x);
        if(res==-1){System.out.print("Element not present in array:");}
        else{System.out.print("Element is present at index:" +res);}
    }
}