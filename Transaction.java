import java.util.*;
public class Transaction {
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
       System.out.println("Enter your target");
       int target=sc.nextInt();
       HashSet<Integer> set=new HashSet<>();
       for(int i=0;i<n;i++)
       {
        int need=target-arr[i];
       
       if(set.contains(need))
       {
        System.out.println(need +"+"+ arr[i] +"="+ target);
       }
       set.add(arr[i]);
      }
    }
    }
