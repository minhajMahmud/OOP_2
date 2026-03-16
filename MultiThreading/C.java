//thread Schedular................................................................


class A extends Thread {
    public void run() {
        String n=Thread.currentThread().getName();
      for(int i = 0; i <3;i++) {
      System.out.println(n);
    }
    }
}
public class C {
    public static void main(String[] args) {
        A t1=new A();
        A t2=new A();
        A t3=new A();
        t1.getName();
        t2.getName();
        t3.getName();
        // t1.setName("t1");
        // t2.setName("t2");
        // t3.setName("t3");
        t1.start();
        t2.start();
        t3.start();
    }
}
