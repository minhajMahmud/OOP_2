import java.io.File;
public class mkdir {
    public static void main(String[] args)throws Exception{
        File file=new File("abc");
       if(file.mkdir()){
        System.out.println("File directory created");
       } else{
        System.out.println("not");
       }
    }
}
