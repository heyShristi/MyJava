public class nestedLoop
{
    public static void main(String[] args) 
    {
      //EXAMPLE
        // for(int i=1; i <= 9; i++)
        // {
        //   for(int j=1; j<=5; j++)
        //   {
        //     System.out.print("("+i+","+j+") ");
        //   }
        //   System.out.println("");
        // }

      //PATTERN 1
    //   int count=1;
    // for(int i=1; i<=5; i++)
    // {
    //   for(int j=1; j<=5; j++)
    //   {
    //     System.out.format("%02d ",count);
    //     count++;
    //   }
    //   System.out.println("");
    // }
  
    // PATTERN#2
    // for(int i=1; i<=5; i++)
    // {
    //   for(int j=1; j<=5; j++)
    //   {
    //     if (i<=j) 
    //     {
    //       System.out.print("*"+ " ");  
    //     }else
    //     {
    //        System.out.print("  ");
    //     }
        
    //   }
    //   System.out.println("");
    // }

    // PATTERN#3

    // for (int i=5; i>=1; i--)
    // {
    //   for(int j=1; j<=5; j++)
    //   {
    //     if (j<i) {
    //       System.err.print("  ");
    //     }else
    //     {
    //       System.out.print("*" + " ");
    //     }
        
    //   }
    //   System.out.println("");
    // }

//OR

  // for(int i=1; i<=5; i++)
  // {
  //      for(int j=1; j<=5; j++)
  //   {
  //      if ((i+j)<=5) 
  //     {
  //     System.out.print("  ");  
  //     }else
  //     {
  //       System.out.print("*"+" ");
  //     }
  //   }
  //   System.out.println("");
    
  // }
  
//PATTERN 3 (IMP)
   for(int i=1; i<=5; i++)
  {
       for(int j=1; j<=5; j++)
    {
       if ((i+j)<=5) 
      {
      System.out.print("  ");  
      }else
      {
        System.out.print("*"+" ");
      }
    }
    for(int k=6; k<=9; k++)
    {
      if ((k-i)<5) 
      {"\
      
      "
        System.out.print("*"+" ");
      }else{
        System.out.print("  ");
      }
    }
    System.out.println("");
  }
}
}
