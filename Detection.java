import java.util.*;
public class Detection {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter a number");
      int n=sc.nextInt();
      System.out.println("enter a elements");
      int[] arr=new int[n];
      for(int i=0;i<n;i++)
       {
         arr[i]=sc.nextInt();
       }
       HashSet<Integer> set=new HashSet<>();
       LinkedHashSet<Integer> duplicate=new LinkedHashSet<>();

      for(int i=0;i<n;i++)
      {
        if(set.contains(arr[i]))
        {
          duplicate.add(arr[i]);
        }else{
          set.add(arr[i]);
        }

      }
if(duplicate.isEmpty())
{
  System.out.println("no duplicate");

}else{
  System.out.println("contain duplicates :"+duplicate);
}





    }
}
