import java.io.FileWriter;
public class WriteFile {
    public static void main(String[] args) {
        try {
            FileWriter f=new FileWriter("test.txt");
            try  {
                f.write("hi guyx");
            } finally{
                f.close();
            }
            System.out.println("success!");
        }
        
        catch (Exception e) {
         System.out.println("error!");
        }
    }
}
