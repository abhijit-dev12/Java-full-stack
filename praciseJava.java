import java.util.*;

public class praciseJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Input 3 numbers A, B, and C, and output their average.

        /* 

        System.out.print("Enter A: ");
        float A = sc.nextFloat();

        System.out.print("Enter B: ");
        float B = sc.nextFloat();

        System.out.print("Enter C: ");
        float C = sc.nextFloat();

        float average = (A+B+C)/3;

        System.out.println("Average: " +average);

        */

        //Input the side of a square and output its area.

        /*

        System.out.print("Enter Side: ");
        float side = sc.nextFloat();

        float area = side*side;

        System.out.print("Area of Square: "+area);

        */

        //You have: Pencil, Pen, Eraser, enters the cost of each item, and we calculate the total.

        System.out.print("Enter the Cost of Pencil: ");
        float pencil = sc.nextFloat();

        System.out.print("Enter the cost of Pen: ");
        float pen = sc.nextFloat();
        
        System.out.print("Enter the cost of Eraser: ");
        float eraser = sc.nextFloat();

        float total = pencil+pen+eraser;

        System.out.print("Total = "+total);
    }
}
