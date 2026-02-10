import java.util.Scanner;

public class arithmetic_operator {

    public static int ToAddTwoIntegers(int n1, int n2) {
        return n1 + n2;
    }

    public static int ToSubtractTwoIntegers(int n1, int n2) {
        return n1 - n2;
    }

    public static int ToMultiplyTwoIntegers(int n1, int n2) {
        return n1 * n2;
    }

    public static double ToDivideTwoIntegers(int n1, int n2) {
        return n1 / n2;
    }

    public static double ToModuloTwoIntegers(int n1, int n2) {
        return n1 % n2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Two Integers :");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        int sum = ToAddTwoIntegers(num1, num2);
        System.out.println("Addition of two integers are : " + sum);

        int difference = ToSubtractTwoIntegers(num1, num2);
        System.out.println("Difference of two integers are : " + difference);

        int product = ToMultiplyTwoIntegers(num1, num2);
        System.out.println("Multiplication of two integers are : " + product);

        double division = ToDivideTwoIntegers(num1, num2);
        System.out.println("Division of two integers are : " + division);

        double modulo = ToModuloTwoIntegers(num1, num2);
        System.out.println("Modulo of two integers are : " + modulo);

    }
}