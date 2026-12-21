import java.io.IOException;     
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
public class FileHandling{
    public static void main(String[] args){
        Path filePath=Path.of("sample.txt"); 
        try{//create and write
            String initContent="Line 1: Hello, Java File Handling!!\n";
            Files.writeString(filePath, initContent);
            System.out.println("1. File created and initial write completed.");
            //APPEND WITHOUT DELETING
            String appendContent="Line 2: Append text without erasing\n";
            Files.writeString(filePath, appendContent, StandardOpenOption.APPEND);
            System.out.println("2. Text appended into the file");
            //READ COMPLETE FILE
            System.out.println("Reading file contents:");
            List<String> lines= Files.readAllLines(filePath);
            for(String line : lines){System.out.println(" "+line);}
            System.out.println("\n 4.File Details:");
            System.out.println("File name:" +filePath.getFileName());
            System.out.println("Absolute Path:"+filePath.toAbsolutePath());
            System.out.println("Size(bytes):"+Files.size(filePath));
            boolean isDeleted=Files.deleteIfExists(filePath);
            System.out.println("\n File Deleted!!"+isDeleted);
        }
    catch(IOException e){
        System.out.println("An error occured."+ e.getMessage());
        e.printStackTrace();
    }}
}
