import java.io.BufferedReader;
import java.io.FileReader;
class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}
class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException(String message){super(message);}
}
public class ExceptionMasterProgram{
    public static void main(String[] args){
        System.out.println("1. Basic try-catch-finally  &multicatch");
        basicAndMultiCatch();
        System.out.println("2. try-with-resources demo(AutoCloseable)");
        tryWithResourcesDemo();
        System.out.println("3. throw,throws, and custom exception");
        customExceptionDemo();
        System.out.println("4. Exception Propagation and chaining");
        exceptionPropagationDemo();
        System.out.println("5. Tricky Edge Case: return inside try/finally");
        System.out.println("Returned value:"+returnOverrideDemo());
    }
    static void basicAndMultiCatch(){
        try{int[] num={10, 20};
        int res=num[1] / 0;
        System.out.println("Result"+res);}
        catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
            System.out.println("Caught specific runtime exception:"+e);
        }
        catch(Exception e){
            System.out.println("Caught general exception:"+e.getMessage());
        }finally{
            System.out.println("finally block executed: Cleaning up resources");
        }
    }
    static void tryWithResourcesDemo(){
        try(BufferedReader br=new BufferedReader(new FileReader("non_existent_file.txt"))){
            System.out.println(br.readLine());
        }catch(Exception e){
            System.out.println("Handled Checked IOException:"+e.getMessage());
        }
    }
    static void customExceptionDemo(){
        try{validateVoterAge(16);}
        catch(Exception e){System.out.println("Custom Checked Exception caught:"+e.getMessage());}
        try{withdrawMoney(500, 1000);}
        catch(InsufficientBalanceException e){
            System.out.println("Custom Unchecked Exception caught:"+e.getMessage());
        }}
        static void validateVoterAge(int age) throws InvalidAgeException{
            if(age<18){throw new InvalidAgeException("Age"+age+"is under 18. Not Eligible");}
        }
        static void withdrawMoney(double balance, double amount){
            if(amount>balance){
                throw new InsufficientBalanceException("Short by $"+(amount-balance));
            }
        }
        static void exceptionPropagationDemo(){
            try {
                level1();
            } catch (RuntimeException e){
                System.out.println("Caught chained exception:"+e.getMessage());
                System.out.println("Original root cause:"+e.getCause());
            }
        }
        static void level1(){level2();}
        static void level2(){try{String text=null;
        text.length();}
        catch(NullPointerException originalException){throw new RuntimeException("Failed during data processing", originalException);
        }}
        @SuppressWarnings("finally")
        static int returnOverrideDemo(){try {
            return 1;
        } catch (Exception e) {
            return 2;
        }
        finally{return 3;}}
}