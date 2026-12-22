public class Demo extends Thread {
    @Override
    public void run() {
        int i=1;
        while (i<10) {
            System.out.print("Hello"+i);
            i++;
        }
    }
    public static void main(String[] args) {
        Demo d=new Demo();
        d.start(); 
        int i=1;
        while(i<10) {
            System.out.println("World"+i);
            i++;
        }
    }
}
