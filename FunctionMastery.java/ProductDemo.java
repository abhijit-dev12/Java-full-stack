//Syntax with Parameters & Return Value (Product of a & b)
import java.util.Scanner;

public class ProductDemo {
    public static int multiply(int a, int b){
        int product = a*b;
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter the Second Number");
        int num2 = sc.nextInt();

        int prod = multiply(num1, num2);
        System.out.println("Product = "+prod);
        sc.close();
    }
}
