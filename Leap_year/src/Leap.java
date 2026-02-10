import java.util.Scanner;

public class Leap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Year : ");
        int year = sc.nextInt();

    /*
    if((year%4 ==0 && year%100!= 0) || year%400 ==0){
        System.out.println("It is a Leap year");
    }else{
        System.out.println("It is not a Leap Year");
    }

     */


        //using ternery operator
        System.out.println(leap(year) ? "Leap Year" : "Not a Leap Year");
    }

    static boolean leap(int year) {
        return ((year%4 ==0 && year%100!=0) || (year%400==0));
    }
}