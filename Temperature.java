//TEMPERATURE CHECK
//1
import java.util.Scanner;
public class Temperature{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Temperature:");
        int temp=sc.nextInt();

        if(temp>25)
            System.out.println("Hot");
        else
            System.out.println("Cool");
        sc.close();

    }

//2
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter Temperature:");
    int temp=sc.nextInt();

    if(temp>25)
        System.out.println("Hot");
    else
        System.out.println("Cool");
    sc.close();

}

//3
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter Temperature:");
    int temp=sc.nextInt();

    if(temp>25)
        System.out.println("Hot");
    else
        System.out.println("Cool");
    sc.close();
    
}
}