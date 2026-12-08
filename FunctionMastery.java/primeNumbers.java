public class primeNumbers {
    public static boolean isPrimeBoolean (int n) {
        if(n<=1) return false;
        if(n==2) return true;

        for(int i = 2; i <=n -1; i ++) {
            if(n%i ==0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPrimeOptimized(int n) {
        if(n<=1) return false;
        if(n==2) return true;

        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i ==0){
                return false;
            }
        }
        return true;
    }

    public static void primeInRange(int n){
        System.out.print("prime from 2 to " + n + ": ");
        for(int i = 2; i <= n; i++) {
            if( isPrimeOptimized(i)) {
                System.out.print(i +" ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        System.out.println("Is 11 prime (Basic)? "+isPrimeBoolean(11));
        System.out.println("Is 22 prime (Optimized)? "+isPrimeOptimized(12));
        primeInRange(25);
    }
}
