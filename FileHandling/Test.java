import java.io.File;
public class Test {
    public static void main(String[] args)throws Exception{
        File file=new File("abc.txt");
       if(file.createNewFile()){
        System.out.println("File created");
       } else{
        System.out.println("filr available");
       }
    }
}
