import java.util.Scanner;

public class conditionalStatment1 {
    public static void main(String[] args) {
        //income tax calculator

        Scanner sc = new Scanner(System.in);

        /*
        int income = sc.nextInt();
        int tax;
        
        if(income<500000){
            tax = 0;
        } else if(income > 500000 && income < 1000000){
            tax =(int) (income * 0.2);
        } else {
            tax = (int) (income * 0.3);
        }

        System.out.println("Your tax is: "+tax);
        */

        //print the largest of 3 

       /*  int a = 1, b = 3, c = 6;

        if((a >= b) && (a >= c)){
            System.out.println("A is largest");
        } else if (b>=c){
            System.out.println("B is largest");
        } else {
            System.out.println("C is largest");
        }
        */

        //ternary operator 
        //if a number is even or odd

       /*  
       int number = 4;
        String type = (number%2==0)? "even" : "odd";
        System.out.println(type);

        */

        /* 

        int marks = 33;

        String reportCard = (marks>=33)? "Pass" : "Fail";
        System.out.println(reportCard);
        */

        //SWITCH STATEMENT

        int number = 2;
        switch(number){
            case 1 : System.out.println("Like");
            break;
            case 2 : System.out.println("Share");
            break;
            case 3 : System.out.println("Comment");
            break;
            default : System.out.println("Subscribe");
        }

    }
}
