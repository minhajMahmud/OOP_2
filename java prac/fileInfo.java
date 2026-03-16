import java.io.File;

class fileInfo {
    public static void main(String[] args) {
        File f = new File("abc.txt"); 
        if (f.exists()) {
            System.out.println("File exists: " + f.getName());
        } else {
            System.out.println("File does not exist.");
        }
    }
}
