import java.io.PrintWriter;
import java.util.Scanner;

public class Br_Pr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
PrintWriter p1=new PrintWriter("extre.txt");
// BufferedWriter bw=new BufferedWriter(p1);
int i=5;
System.out.println("using printwriter");
while (i!=0) {
    String s=sc.nextLine();
p1.println(s);
i--;

}
p1.flush();
p1.close();

        }

        catch(Exception e){

        }
    }
}
