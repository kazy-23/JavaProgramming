package rekursija;

public class Rekursija {

    public static void main(String[] args) {
        System.out.println(fib(4));
        System.out.println(fib(45));
        System.out.println(fib(46));
    }

    public static int fib(int n) {
        if (n > 2) {
            return fib(n - 1) + fib(n - 2);
        } else {
            return 1;
        }
    }

}
