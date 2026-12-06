public class TwoDArray
{
    public static void main(String []args)
    {
      int A[][]=new int[4][4];
      int B[][]={{1,2,3},{3,4,5},{5,6,7}};

      int C[][];
      C=new int[4][5];

      int[][] D=new int[5][5];

      //int[] E, []F; /*wrong*/

      int[] E,F[];    /*E[] is 1-D Array */   
                     /*F[][] is 2-D Array */
      E=new int[4];
      F=new int[4][4];

      int[] G,H,I,J[];  /*G, H, I, All are 1-D Array Except J is 2D */

      //PRINTING

    for(int i=0; i<B.length; i++)
    {
        for(int j=0; j<B[0].length; j++)
        {
            System.out.print(B[i][j]);
        }
        System.out.println("");
    }
    for(int x[]:A)
      {
        for(int y:x)
        {
            System.out.print(y);
        }System.out.println("");
      }

    for(int x[]:B)
      {
        for(int y:x)
        {
            System.out.print(y);
        }System.out.println("");

      }

      //JAGGED ARRAY

    int K[][]=new int[3][];
    K[0]=new int[3];
    K[1]=new int[5];
    K[2]=new int[8];

    for(int i=0; i<K.length; i++)        /*TO GO THROUGH ROWS */
    {
      for (int j=0; j<K[i].length; j++) /*TO GO THROUGH COLUMNS */
      {
        System.out.print(K[i][j]);
      }
      System.out.println("");
    }


    }
}
