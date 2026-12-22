class MyData {
    int value=0;
    boolean flag=true;

    synchronized void set(int v){
        while (flag!=true)
            try{wait();}catch(Exception e){}
        value=v;
        flag=false;
        notify();
    }
    synchronized int get(){
        int x=0;
        while(flag!=false)
            try{wait();}catch(Exception e){}
        x=value;
        flag=true;
        notify(); 
        return x;
    }
}
class Producer extends Thread {
    MyData d;
    Producer(MyData d){this.d=d;}

    public void  run(){
        int count=1;
        while(count<12){
            d.set(count);
            System.out.println("producer "+count);
            count++;
        }
    }
}
class Consumer extends Thread {
    MyData d;
    Consumer(MyData d){this.d=d;}
    public void run(){
        int i=1;
        while(i<12){
            int x=d.get();
            System.out.println("consumer "+x);
            i++;
        }
    }
}
public class ITC {
    public static void main(String[] args) {
        MyData dat=new MyData();
        Producer p=new Producer(dat);
        Consumer c=new Consumer(dat);
        p.start();
        c.start();
    }
}
