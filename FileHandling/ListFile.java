import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ListFile {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("test.txt");
          BufferedWriter bw = new BufferedWriter(fw);
            FileReader fr = new FileReader("key.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();  
            while (line != null) {
                bw.write(line);   
                bw.newLine();    
                line = br.readLine(); 
            }
            bw.flush();
            bw.close();
            br.close();
        } catch (IOException e) {
            e.printStackTrace();  
        }
    }
}
