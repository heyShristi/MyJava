class MyThread extends Thread {
    public MyThread(String name) {super(name);}
    public void run() {
        int count=1;
        while(count<=100) {
            System.out.println(count++);
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException e){System.out.println(e);}
        }
    }
}
public class ThreadSleep {
    public static void main(String[] args) throws Exception {
        MyThread t=new MyThread("My1");
        t.start();
        t.interrupt();
    }
}
