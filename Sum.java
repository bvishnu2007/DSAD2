import java.util.*;
public class Sum {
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
    System.out.println(sum);
}
}//tc=O(n)
//sc=O(n)