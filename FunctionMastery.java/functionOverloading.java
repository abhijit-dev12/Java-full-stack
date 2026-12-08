public class functionOverloading {
    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum (int a, int b, int c) {
        return a + b + c;
    }

    public static float sum (float a, float b) {
        return a+ b;
    }

    public static void main(String[] args) {
        System.out.println("Sum of 2 ints: "+sum(5,3));
        System.out.println("Sum of 3 ints: "+sum(2, 3, 4));
        System.out.println("Sum of floats: "+sum(3.5f,6.9f));
    }
}
