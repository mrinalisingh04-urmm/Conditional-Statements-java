//VOTING ELIGIBILITY 
// 1
import java.util.Scanner;
public class Voting{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age:");
        int age=sc.nextInt();

        if(age>=18)
            System.out.println("Eligible");
        else
            System.out.println("Not Eligible");
        sc.close();
    }

//2
  {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter age:");
    int age=sc.nextInt();

    if(age>=18)
        System.out.println("Eligible");
    else
        System.out.println("Not Eligible");
    sc.close();
  }

//3
{
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter age:");
  int age=sc.nextInt();

  if(age>=18)
    System.out.println("Eligible");
  else
    System.out.println("Not Eligible");
  sc.close();
  }
}