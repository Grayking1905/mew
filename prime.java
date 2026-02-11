import java .io.*;
import java.lang.*;
import java.util.*;

class prime
{
    public static void main(String args[])
    {
     int i,j,n;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number");
    n=sc.nextInt();
    System.out.println("The prime factors are:");
        for(i=2;i<=n;i++)
        {
            while(n%i==0)
            {
                System.out.print(i+" ");
                n=n/i;
            }
        }
    }
}