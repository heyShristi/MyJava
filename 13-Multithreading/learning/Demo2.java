public class Demo2 implements Runnable{
    public void run(){
        int i=1;
        while(i<6){
            System.out.println("hello"+1);
            i++;
        }
    }
    public static void main(String[] args) {
        Demo2 d=new Demo2();
        Thread t=new Thread(d);
        t.start();
        int i=1;
        while(i<6) {
            System.out.println("World"+i);
            i++;
        }
    }
}
