public class TwoDArrayPractice {
    public static void main(String[] args) {
        int A[][]={{2,3,5},{5,6,7},{9,8,7}};
        int B[][]={{1,2,3},{3,4,5},{6,7,8}};
        int C[][]=new int[3][3];  
      
    // MATRIX ADDITION
    // for(int i=0; i<3; i++)
    // {
    //     for(int j=0; j<3; j++)
    //     {
    //         C[i][j] = A[i][j] + B[i][j];
    //         System.out.print(C[i][j]+" ");
    //     }
    //     System.out.println("");
    // }

    //MATRIX MULTIPLICATION
    int D[][]=new int[3][3];
    for(int i=0; i<3; i++)
    {
        for(int j=0; j<3; j++)
        {
            for(int k=0; k<3; k++)
            {
                D[i][j]+=A[i][k]*B[k][j];
               
            }
        }
        
    }
    for(int x[]:D)
    {
        for(int y:x)
        {
             System.out.print(y+" ");
        }
        System.out.println("");
    }
}
}
