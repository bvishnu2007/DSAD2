 import java.util.*;
public class Count {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a number");
    int n=sc.nextInt();
    int[] arr = new int[n];
    for(int i=0;i<n;i++)
    {
         arr[i]=sc.nextInt();
    }
    int even=0;
    int odd=0;
    for (int i=0;i<n;i++){
       if(i%2==0)
       {
        even++;
       }else{
        odd++;
       }
    }
    System.out.println("even"+even);
    System.out.println("odd"+odd);
}
} 

