class My extends Thread {
    public void run() {
        int i=1;
        while(i<1000) {
            System.out.println(i++ +"MyThread");
        }
    }
}
public class DaemonJoinYield {
    public static void main(String[] args) {
        My t=new My();
        t.setDaemon(true); //Daemon thread
        t.start(); 
        try{Thread.sleep(1000);}catch(Exception e){System.out.println(e);}

        //join
        Thread mainThread=Thread.currentThread();
        try{mainThread.join();}catch(InterruptedException e){System.out.println(e);}

        //yeild
        int i=1;
        while (i<1000){
            System.out.println(i++ +"main");
            Thread.yield();
        } 
        
    }
}
