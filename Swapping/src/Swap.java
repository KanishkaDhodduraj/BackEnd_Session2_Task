import java.util.Scanner;

public class Swap{

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter values to swap : ");
        int x=sc.nextInt();
        int y=sc.nextInt(),temp;

        System.out.println("Swapping with temporary variable");
        System.out.println("Before Swapping : \nx= "+ x +"\ny= "+y);
        temp=x;
        x=y;
        y=temp;
        System.out.println("After Swapping: \nx= "+x +"\ny= "+y);

        System.out.println("Swapping without temporary variable");
        System.out.println("Before Swapping : \nx= "+ x +"\ny= "+y);
        x=x+y;
        y=x-y;
        x=x-y;
        System.out.println("After Swapping: \nx= "+x +"\ny= "+y);

    }

}