class Student
{
    public String name;
    public int rollNo;
    public String course;
    public int m1, m2, m3;

    public int total()
    {
        return m1+m2+m3;
    }
    public double avg()
    {
        return total()/3;
    }
    public String toString()
    {
        return "Name:"+name+"\n"+"Roll No: "+rollNo+"\n"+"Course: "+course+"\n"+
        "Grade: "+grade();
    }
    public char grade()
    {
        if(total()>79)
            return 'A';
        if(total()>59)
            return 'B';
        if(total()>39)
            return 'C';
        else
            return 'F';
    }
}
public class Grade {
    public static void main(String[] args)
    {
        Student S=new Student();
        S.name="Ajay";
        S.course="Phychology";
        S.m1=38;
        S.m2=12;
        S.m3=76;
        System.out.println(S.grade());
    }
}
