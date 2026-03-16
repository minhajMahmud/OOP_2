import java.io.File;
public class File_Path {
    public static void main(String[] args)throws Exception{
        File file=new File("D:\\2-1\\OOP2\\FileHandling\\text.txt");
     boolean path=file.isAbsolute();
      System.out.println(".txt file created" +path);
    }
}
