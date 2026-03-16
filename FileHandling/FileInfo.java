import java.io.File;
public class FileInfo {
    public static void main(String[] args)throws Exception {
        File f=new File("test.txt");
        
        if(f.exists()){
            System.out.println("File exists");
            System.out.println("file " + f.getAbsolutePath());
            System.out.println("file is writable    "   +f.canWrite());
        }else{
            System.out.println("File does not exist");
        }

    }
}
