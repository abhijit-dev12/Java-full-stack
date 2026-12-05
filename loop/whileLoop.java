import java.util.*;

public class whileLoop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //print hello world 10 times

  /*       int counter = 0;
        while(counter<10){
            System.out.println("Hello World");
            counter++;
        }
        System.out.println("Printed Hello World 10 times"); */

        //print number from 1 to 10

        /* int counter = 1;
        while(counter<=10){
            System.out.println(counter);
            counter++;
        } */

            /* System.out.print("Enter Range: ");
            int range = sc.nextInt();
            int counter = 1;

            while(counter<=range){
                System.out.print(counter+ " ");
                counter++;
            }
            System.out.println(); */

            /* System.out.print("Enter number : ");
            int n = sc.nextInt();
            int sum = 0;
            int i = 1;

            while(i<=n){
                sum = sum +i;
                i++;
            }
            System.out.println("sum of n number is : "+sum); */

            //PRINTING EVEN AND ODD NUMBER FROM 1 TO 20

            System.out.print("Enter odd : ");
            int odd = sc.nextInt();
            int i=1;

            while(i<=odd){
                i+=2;
                System.out.println(i);
            }

            System.out.print("Enter Even: ");
            int even = sc.nextInt();
            int j = 0;

            while(j<=even){
                j+=2;
                System.out.println(j);
            }

    }
}
