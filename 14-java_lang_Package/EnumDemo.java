enum Dept{
    IT("Block A",274),CS("Block B",345),HS("Block C",112),ME("Block D",126);//convension UpperCase

    String loc;
    int students;

    //Constructor: Only Default or Private
    private Dept(String loc, int students ){ 
        this.loc=loc;
        this.students=students;
    }

    int getStudent(){return students;}
    String getLoc(){return  loc;}

    //Methods
    public void display(){
        System.out.println(this.getClass()+" "+this.ordinal()+" "+this.name());
    }

}
public class EnumDemo {
    public static void main(String[] args) {
        Dept d=Dept.CS;
        Dept d2=Dept.HS;
        d.display();

        System.out.println(d.getDeclaringClass());
        System.out.println(d.getLoc());
        System.out.println(d.getStudent());
       
    
        switch (d) {
            case IT:System.out.println("Head: SR Shankar\nBlock A");
                break;
            case CS:System.out.println("Head: John Smith\nBlock B");
                break;
            case HS:System.out.println("Head: Mr AKS\nBlock C");
                break;
            case ME:System.out.println("Head: VR SHubramanyum\nBlock D");
                break;
        
            default:
                break;
        }
        Dept[] list=Dept.values();
        for(Dept x:list){
            System.out.println(x);
        }
     
    }
}
