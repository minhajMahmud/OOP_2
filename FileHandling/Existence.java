import java.io.File;
public class Existence{
    public static void main(String[] args)throws Exception{
        File file=new File("exixt");
      System.out.println(file.exists());
      file.mkdir();
      System.out.println(file.exists());
    }
}
