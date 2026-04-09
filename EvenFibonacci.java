import java.util.*;

public class EvenFibonacci {
    public static void main(String[] args) {
        int n = 100;
        int a = 0, b = 1, sum = 0;

        while(b <= n) {
            if(b % 2 == 0)
                sum += b;

            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println("Sum: " + sum);
    }
}