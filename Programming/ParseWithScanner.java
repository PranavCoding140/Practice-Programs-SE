//sample program to parse a java file 
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class ParseWithScanner{
    public static void main(String[] args){
        File file=new File("data.txt");
        try(Scanner sc=new Scanner(file)){
            sc.useDelimiter(",|\\R");
            while(sc.hasNext()){
                String name=sc.next();
                int age=sc.nextInt();
                System.out.println(name+"is"+age+"years old");
            }
        }
        catch(FileNotFoundException e){
            System.err.println("File not Found:"+e.getMessage());
        }
    }
}