class CellPhone
{
    public String PhoNo;
    public String imie;

    public CellPhone(){ /* I Don't Know What to Write in It */ }

    public void call(String num){
        System.out.println("Calling "+num+"...");
    }
    public void saveContact(String num){
        System.out.println(num+"is Saved!");
    }
    public void deleteContact(String num){
        System.out.println(num+" is deleted!");
    }
}

class SmartPhone extends CellPhone
{
    public String mac;

    public void playMusic(){
        System.out.println("Music is Playing...");
    }
    public void click(){
        System.out.println("Picture is Clicked!");
    }
    public void dltPicture(){
        System.out.println("Picture Deleted!");
    }
    public void goSettings(){
        System.out.println("Opening Settings...");
    }

}
public class Phone {
    public static void main(String[] args) {
        SmartPhone samsung=new SmartPhone();
        String phoNo="8982413174";
        String imie="00192876540987654dfghjk";
        String mac="*&96-8755";

        samsung.call("8982413175");

    }
}
