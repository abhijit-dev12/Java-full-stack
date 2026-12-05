// Call by Value Demo (Swapping two numbers)
public class CallByValueDemo {
    public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside Swap Function : a = "+ a + " b = "+b);
    }

    public static void main(String[] args){
        int a = 5;
        int b = 10;

        swap(a, b);

        System.out.println("Inside Swap Function : a = "+ a + " b = "+b);
    }
}
