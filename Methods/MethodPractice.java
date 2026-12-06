public class MethodPractice
{
    static void update(int A[], int index, int value)
    {
        A[index]=value;
    }    

    static int change2(int x, int value)
    {
        x=value;
        return x;
    }
public static void main(String []args)
{
    int A[]={2,4,6,8,10};

    for(int x:A)
    {
        System.out.print(x+" ");
    }
    System.out.println("");

        update(A, 2, 20);

    for(int x:A)
    {
        System.out.print(x+" ");
    }
    
    System.out.println("");

    int a=10;
    int b=change2(a, 200);
    System.out.println("Value of primitive dataType: "+b);
}
}
