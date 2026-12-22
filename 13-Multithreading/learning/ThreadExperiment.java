class MyThread extends Thread {
    public MyThread(String name){super(name);}
    
    public void run() {
        for(int i=1; i<=20; i++) {
            System.out.println(getName()+": "+i);

            try{
                Thread.sleep(500);
            }
            catch(InterruptedException e) {
                System.out.println(e);

                System.out.println("Status: "+isInterrupted());
                System.out.println("Interrupted(): "+Thread.interrupted());
                System.out.println("Status after interrupted: "+isInterrupted());

            }
        }
        System.out.println("Thread Ends");
    } 
}
public class ThreadExperiment {
    public static void main(String[] args) throws InterruptedException {
        MyThread t=new MyThread("Kittu");
        t.start();
        Thread.sleep(2000);
        System.out.println("\nSending interruption request...\n");
        t.interrupt();
    }
}
