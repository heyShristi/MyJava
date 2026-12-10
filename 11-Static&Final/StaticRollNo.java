import java.time.LocalDate;
class Student {
    private String rollNo;
    static private int count=1;
    private String name;
    
    public Student(String name) {
        this.name=name;
        rollNo=assignRollNo();
    }
    private String assignRollNo() {
        int year=LocalDate.now().getYear();
        String rn=name+": "+"Univ-"+year+"-"+count;
        count++;
        return rn;
    }
    
    public String getRollNo() { return rollNo;}

}
public class StaticRollNo {
    public static void main(String[] args) {
        Student s1=new Student("Akash");
        Student s2=new Student("Smith");
        Student s3=new Student("Mioley");

        System.out.println(s1.getRollNo());
        System.out.println(s2.getRollNo());
        System.out.println(s3.getRollNo());
    }
}
