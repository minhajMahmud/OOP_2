// By implementing Runnable interface............................................................

class A implements Runnable {
    public void run() {
        for (int i = 0; i <5;i++){
            try {
                System.out.println("Thread found");
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("An error occurred in thread: " + e.getMessage());
            }
        }
       
    }
}

class A1 {
    public static void main(String[] args) throws Exception {
      //  A test = ;
        Thread t = new Thread(new A());
        t.start(); 
        System.out.println("Main Thread started");
        Thread.sleep(1000);
    }
}
