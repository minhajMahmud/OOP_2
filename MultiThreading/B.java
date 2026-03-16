//By extends Thread Class................................................................
class A extends Thread{
    public void run() {
        for(int i = 0; i < 5;i++){
        System.out.println("Thread");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
}
class B{
    public static void main(String[] args) throws Exception{
        A test=new A();
        
        for(int i = 0; i <5;i++){
      
            System.out.println("Main Thread started");
        }
        test.start(); 
      Thread.sleep(1000);
    }
}