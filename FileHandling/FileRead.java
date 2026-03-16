import java.io.FileReader;
import java.io.IOException;

public class FileRead {
    public static void main(String[] args) {
        try {
            FileReader f = new FileReader("test.txt");
            try {
                int i;
                while ((i = f.read()) != -1) { 
                    System.out.print((char) i);
                }
            } finally {
                f.close(); // Ensure the file is closed
            }
            System.out.println("\nSuccess!");
        } catch (IOException e) {
            System.out.println("Error! File not found or unable to read file.");
        }
    }
}
