//NUMBER IN RANGE (1-100)
//1
import java.util.Scanner;
public class RangeCheck{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter number:");
        int n=sc.nextInt();

        if(n>=1&&n<=100)
            System.out.println("Within Range");
        else
            System.out.println("Out of Range");
        sc.close();
    }

//2 
{
    Scanner sc=new Scanner(System.in);
    
    System.out.print("Enter number");
    int n=sc.nextInt();

    if(n>=1&&n<=100)
        System.out.println("Within Range");
    else
        System.out.println("Out of Range");
    sc.close();
}

//3
{
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();

    if(n>=1&&n<=100)
        System.out.println("Within Range");
    else
        System.out.println("Out of Range");
    sc.close();
}
}