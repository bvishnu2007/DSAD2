 import java.util.*;
public class AVG {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a number");
    int n=sc.nextInt();
    int[] arr = new int[n];
    for(int i=0;i<n;i++)
    {
         arr[i]=sc.nextInt();
    }
    int sum=0;
    for (int i=0;i<n;i++){
       sum=sum+arr[i];
    }
    int AVG=sum/arr.length;
    System.out.println(sum);
    System.out.println(AVG);
}
} 
