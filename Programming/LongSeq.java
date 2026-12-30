//implement lcs in java
import java.util.Arrays;
import java.util.Scanner;
public class LongSeq{
    static int lcsRec(String s1, String s2, int m, int n, int[][] memo){
        if(m==0 || n==0){return 0;}
        if(memo[m][n]!=-1){return memo[m][n];}
        if(s1.charAt(m-1)==s2.charAt(n-1)){
            return memo[m][n]=1+lcsRec(s1, s2, m-1, n-1, memo);
        }
        return memo[m][n]=Math.max(lcsRec(s1, s2, m, n-1, memo), lcsRec(s1, s2, m-1, n, memo));
    }
    static int lcs(String s1, String s2){
        int m=s1.length();
        int n=s2.length();
        int[][] memo=new int[m+1][n+1];
        for(int i=0;i<=m;i++){Arrays.fill(memo[i], -1);}
        return lcsRec(s1, s2, m, n, memo);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1, s2;
        System.out.println("Enter the First String:");
        s1=sc.nextLine();
        System.out.println("Enter the Second String:");
        s2=sc.nextLine();
        System.out.println(lcs(s1, s2));
    }
}