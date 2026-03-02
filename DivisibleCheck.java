//DIVISIBLE BY 3 AND 7
//1
import java.util.Scanner;
public class DivisibleCheck{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number:");
        int n=sc.nextInt();

        if(n%3==0&&n%7==0)
            System.out.println("Divisible by both 3 and 7");
        else
            System.out.println("Not divisible by both");
        sc.close();
    }

//2
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter number:");
    int n=sc.nextInt();

    if(n%3==0&&n%7==0)
        System.out.println("Divisible by both 3 and 7");
    else
        System.out.println("Not divisible by both");
    sc.close();
}

//3
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter number:");
    int n=sc.nextInt();

    if(n%3==0&&n%7==0)
        System.out.println("Divisible by both 3 and 7");
    else
        System.out.println("Not divisible by both");
    sc.close();
}
}