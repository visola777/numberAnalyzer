import java.util.*;

public class NumberAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("Even: " + (n % 2 == 0));
        int sum = 0, temp = n;
        while (temp > 0) { sum += temp % 10; temp /= 10; }
        System.out.println("Digit sum: " + sum);

        boolean prime = n > 1;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) prime = false;
        System.out.println("Prime: " + prime);
    }
}
