class MyData {
    public void display(String str){
        synchronized(this) { 
            for(int i=0; i<str.length(); i++){   //critical section
            System.out.print(str.charAt(i));
            try{Thread.sleep(100);} catch(Exception e){System.out.println(e);}
        }
    }
    }
}
class MyThread1 extends Thread {
    MyData d;
    public MyThread1(MyData d){this.d=d;}
    public void run(){ d.display("Hello World");}
}
class MyThread2 extends Thread {
    MyData d;
    public MyThread2(MyData d){this.d=d;}
    public void run(){ d.display("Welcome All");}
}
public class SyncDemo {
    public static void main(String[] args) {
        MyData d=new MyData();
        MyThread1 t1=new MyThread1(d);
        MyThread2 t2=new MyThread2(d);

        t1.start();
        try{Thread.sleep(1000);} catch(Exception e){System.out.println(e);}
        //t1.interrupt();
        t2.start();
    }
}
