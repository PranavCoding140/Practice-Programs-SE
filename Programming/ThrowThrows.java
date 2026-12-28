//sample program to understand exception handling in java, throw and throws together
public class ThrowThrows{
    static void validate(int age) throws Exception{
        if(age<18){throw new Exception("Not Eligible");}
    }
    public static void main(String[] args){
        try{
            validate(16);}
            catch(Exception e){System.out.println(e.getMessage());}
    }
}