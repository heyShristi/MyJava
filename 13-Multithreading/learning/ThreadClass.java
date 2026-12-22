class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
        setPriority(Thread.MIN_PRIORITY+3);
    }
}
public class ThreadClass {
    public static void main(String[] args) {
        //constructor
        MyThread t=new MyThread("My");
        //method
        System.out.println("ID: "+t.getId());
        System.out.println("Name: "+t.getName());
        t.start();
        System.out.println("State: "+t.getState());
        System.out.println("Priority: "+t.getPriority());
        System.out.println("IsAlive: "+t.isAlive());

    }
}