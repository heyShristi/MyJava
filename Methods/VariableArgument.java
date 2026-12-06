public class VariableArgument
{
    static void show(int...x)
    {
        for(int a:x)
        {
            System.out.println(a);
        }
    }
    static void showList(int start, String...S)
    {
        for(int i=0; i<S.length; i++)
        {
             System.out.println(start+". "+S[i]);
             start++;
        }
    }
public static void main(String...args)
{
    showList(2, "sarika", "mikasa","suresh");
}
}