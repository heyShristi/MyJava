class Board {
    String text;
    int count=0;
    int noOfStudent=0;

    void attendance(){
        noOfStudent++;
    }

    synchronized void write(String msg){
        System.out.println("Teacher is writting: "+msg);

        while(count!=0)
            try{wait();}catch(Exception e){}
        text=msg;
        count=noOfStudent;
        notifyAll();
    }
    synchronized String read(){
        while(count==0)
            try{wait();}catch(Exception e){}
        String msg=text;
        count--;

        if(count==0){
            notify();}
        return msg;
    }
}
class Teacher extends Thread{
    Board b;

    public Teacher(Board b) {this.b=b;}

    String[] notes={"Java is a programming language","It is OOPs","It is plateform independent","It supports Threads.","end"};

    public void run() {
        for(int i=0; i<notes.length; i++)
            b.write(notes[i]);
    }
}
class Student extends Thread{
    Board b;
    String name;

    public Student(Board b, String name){
        this.b=b;
        this.name=name;
    }

    public void run() {
        b.attendance();
        String msg;

        while(!(msg=b.read()).equals("end")) {
            System.out.println(name+" is reading, "+msg);
        }
    } 
}
public class TeacherStudent {
    public static void main(String[] args) {
        Board b=new Board();
        Teacher t=new Teacher(b);
        Student s1=new Student(b, "John");
        Student s2=new Student(b, "Smith");
        Student s3=new Student(b, "Rohan");

        t.start();
        
        s1.start();
        s2.start();
        s3.start();
    }
}
