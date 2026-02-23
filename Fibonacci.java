import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        int a=0,b=1,next;
        int fib;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number ");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
          System.out.println(a);
          next=a+b;
          a=b;
          b=next;
        }
    }
}
