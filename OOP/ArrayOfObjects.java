class Subject{
    private long subId;
    private String name;
    private int maxMarks;
    private int marksObtain;

    public Subject(long subId, String name)
    {
        this.subId=subId;
        this.name=name;
        setMaxMarks(maxMarks);
        setObtain(marksObtain);
    }
    public Subject(long subId, String name, int maxMarks)
    {
        this.subId=subId;
        this.name=name;
        setMaxMarks(maxMarks);
        setObtain(marksObtain);
    }

    public long getId(){return subId;}
    public int getmax(){return maxMarks;}
    public String name(){return name;}
    public int getObtain(){return marksObtain;}

    public void setMaxMarks(int maxMarks)
    {
        this.maxMarks=maxMarks;
    }
    public void setObtain(int marksObtain)
    {
        this.marksObtain=marksObtain;
    }

    public boolean isPass()
    {
        return marksObtain>=maxMarks/10*4;
    }
    public String toString()
    {
        return "\n"+"SubID: "+subId+"\n"+"Subject: "+name+"\n"+"MM: "+maxMarks+"\n"+
        "MO: "+marksObtain+"\n"+"IsPass: "+isPass();
    }

}
public class ArrayOfObjects {
    public static void main(String[] args) {
        Subject sub[]=new Subject[3];

        sub[0]=new Subject(101, "Data Structure", 100);
        sub[1]=new Subject(102, "Algorithm", 100);
        sub[2]=new Subject(103, "OS", 100);

        for (Subject s : sub)
        {
            System.out.println(s);    
        }


    }
    
}
