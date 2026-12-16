//method 3 for binary search, using arrays.binsearch(), inbuilt method in java
import java.util.Arrays;
public class BinS3{
    public static void main(String[] args){
        int a[]={10, 20, 15, 22, 35};
        Arrays.sort(a);//sort method inbuilt in arrays class
        int x=22;
        int res=Arrays.binarySearch(a, x);
        System.out.println("Element to be searched is:"+x);
        if(res>=0){
            System.out.println(x+"found at index"+res);
        }
        else{System.out.println(x+"Not Exist");}
        x=40;
        res=Arrays.binarySearch(a, x);
         System.out.println("Element to be searched is:"+x);
        if(res>=0){
            System.out.println(x+"found at index"+res);
        }
        else{System.out.println(x+"Not Exist");}
    }
}