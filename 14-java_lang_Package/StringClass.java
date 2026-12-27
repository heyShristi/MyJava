class SetGet {
    StringBuilder s=new StringBuilder("set");

    void set() {
        for(int i=1; i<1000; i++)
            s.append(i);
    }

}
class Counter extends Thread{
    SetGet sg;

    Counter(SetGet sg){
        this.sg=sg;
    }
    public void run(){
        sg.set();
    }
}
public class StringClass {
    public static void main(String[] args) {
        SetGet sg=new SetGet();
        System.out.println(sg.s.length());

        Counter c1=new Counter(sg);
        Counter c2=new Counter(sg);
        c1.start();
        c2.start();

        try{
            c1.join();
            c2.join();}catch(InterruptedException e){System.out.println(e);}
        System.out.println(sg.s.length());
        System.out.println(sg.s);
    }
}