//sample java program to build an ast for loops and conditionals, also count classes and methods
import java.util.Scanner;
public class MetricsAnalyzer{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int i;
        for(i=0;i<=5;i++){System.out.println("Building an AST for loops and conditionals");
        if(i%2==0){System.out.println("This is even condtion");}
        else{System.out.println("This is odd condition");}}
        int n;
        System.out.println("Enter n");
        n=sc.nextInt();
        switch (n){
            case 1:
                System.out.println("Case 1");
                break;
            case 2:
                System.out.println("Case 2");
                break;
            default:
            System.out.println("Default");
        }
    }
}