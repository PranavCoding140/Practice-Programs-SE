public class LastWordMaster{
    static int usingBuiltIn(String s){
        s=s.trim();//trim method removes first and last spaces
        int lastSpace=s.lastIndexOf(' ');//-1 if no space exist
        return s.length()-lastSpace-1;
    }
    static int usingSplit(String s){
        String[] words=s.trim().split("//s+");//split into words and return last length
        return words[words.length-1].length();
    } 
    static int usingReverse(String s){
        int i=s.length()-1;
        int count=0;
        while(i>=0 && s.charAt(i)==' '){i--;}
        while(i>=0 && s.charAt(i)!=' '){count++;
        i--;}
        return count;
    }
    static void traceReverse(String s){
        System.out.println("Trace for \""+s+"\"");
        System.out.println("i\tchar\taction\tcount");
        int i=s.length()-1;
        int count=0;
        while(i>=0 && s.charAt(i)==' '){System.out.println(i+"\t' '\tskip\t"+count);
        i--;}
        while(i>=0 && s.charAt(i) != ' '){count++;
        System.out.println(i+"\t"+s.charAt(i)+"\tcount\t"+count);
        i--;}
        System.out.println("Stopped at i="+i+",answer="+count);
    }
    public static void main(String[] args){
        String[] tests={
            "hello world",
            "fly me to the moon",
            "Tera Bhai Seedhe Maut",
            "Godfather has a great impact"
        };
        System.out.println("Input\t\t\t\tBuiltIn\tSplit\tReverse\tMatch");
        for(String t : tests){
            int a=usingBuiltIn(t);
            int b=usingSplit(t);
            int c=usingReverse(t);
            boolean same=(a==b) && (b==c);
            System.out.printf("%-30s\t%d\t%d\t%d\t%s%n", "\""+t+"\"", a, b, c, same ? "YES" : "NO");
        }
        traceReverse("fly me ");
    }
}