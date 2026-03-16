import java.io.File;
public class File_directory {
    public static void main(String[] args)throws Exception{
        File file=new File("kam");
      file.mkdir();
      File f1=new File("back","demo.txt");
      f1.createNewFile();
      System.out.println("demo.txt file created");
    }
}
