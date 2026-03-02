//ATM WITHDRAWAL
//1
import java.util.Scanner;
public class ATM{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter balance:");
        double balance=sc.nextDouble();
        System.out.print("Enter withdrawal amount:");
        double amount=sc.nextDouble();

        if(amount<=balance)
            System.out.println("Transaction Successful");
        else
            System.out.println("Insufficient Balance");
        sc.close();
    }

//2
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter balance:");
    double balance=sc.nextDouble();
    System.out.print("Enter withdrawl amount:");
    double amount=sc.nextDouble();

    if(amount<=balance)
        System.out.println("Transaction Successful");
    else
        System.out.println("Insufficient Balance");
    sc.close();
}

//3
{Scanner sc=new Scanner(System.in);
System.out.print("Enter balance");
double balance=sc.nextDouble();
System.out.print("Enter amount");
double amount=sc.nextDouble();

if(amount<=balance)
    System.out.println("Transaction Successful");
else
    System.out.println("Insufficient Balance");
sc.close();
}

}