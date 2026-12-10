public class regExpression {
    public static void main(String[] args) {
        String str="abc7";
        //System.out.println(str.matches("ab")); //exactly same:true

       // System.out.println(str.matches(".")); //any 1 char/digit
        
        //  System.out.println(str.matches("[abcd]"));//one of them

       // System.out.println(str.matches("[^ab]"));//except these digits

        // System.out.println(str.matches("[abc][vplo]")); //one from each box

       //System.out.println(str.matches("a|b")); //or    

    //    System.out.println(str.matches("\\w")); //digit or alphabet; W for ^w

    //    System.out.println(str.matches("\\s")); //space; S for ^s

    //    System.out.println(str.matches("\\d")); //digit; D for ^d

     // System.out.println(str.matches(".{3,8}"));   // atleat 3 char atmost 8 char

        // System.out.println(str.matches("\\w*@gmail(.*)"));

      System.out.println(str.matches("(\\w{8,8})"));
       

    }
}