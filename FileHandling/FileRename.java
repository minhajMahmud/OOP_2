import java.io.File;
public class FileRename {
   public static void main(String[] args) {
    File f=new File("test.txt");
    File r=new File("hamkok.txt");
    try {
     if(f.exists()){
        System.out.println(f.renameTo(r));
     }

    } catch (Exception e) {
        
    }
   } 
}
