//method 2 for binary search
public class BinS2{
    static int binsearch(int a[], int l, int r, int x){
        if(r>=1){int m=l+(r-1)/2;
        if(a[m]==x){return m;}
        if(a[m]>x){return binsearch(a, 1, m-1, x);}
        else{
        return binsearch(a, m+1, r, x);}
        }
        return -1;
    }
    public static void main(String[] args){
        int a[]={2, 3, 4, 5, 6};
        int n=a.length;
        int x=5;
        int res=binsearch(a, 0, n-1, x);
        System.out.println("Element to be searched is:"+x);
        if(res==-1){System.out.println("Element not present in array:");}
        else{System.out.println("Element found at index:"+res);}
    }
}