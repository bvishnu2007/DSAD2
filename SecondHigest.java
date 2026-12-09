import java.util.*;
public class SecondHigest {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter a array size");
      int n=sc.nextInt();
      System.out.println("enter a  array elements");
      int[] arr=new int[n];
      for(int i=0;i<n;i++)
       {
         arr[i]=sc.nextInt();
       }
       int higest=arr[0];
       int SecondHigest=0;
       boolean found=false;
       for(int i=1;i<n;i++){
        if(arr[i]>higest)
        {
            SecondHigest=higest;
            higest=arr[i];
            found =true;
        }
        else if( arr[i] < higest)
        {
            if(found == false || arr[i]>SecondHigest)
            {
                SecondHigest=arr[i];
                found =true;
            }

        }
       }
       if(found == false)
       {
        System.out.println("no secondhigest");

       }else{
        System.out.println( "second highest:"+SecondHigest);
       }


    }
}
 