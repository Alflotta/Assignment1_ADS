import java.util.Scanner;

public class Task3 {
    public static int pow(int b, int n){
        if (n == 0) return 1;
        return b * pow(b, n - 1);
    }

    public static int spow(int b, int n){
        if (n == 0) return 1;
        return pow(b, n) + spow(b, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int b = sc.nextInt();
        int n = sc.nextInt();

        int result = spow(b, n);
        System.out.println(result);
    }
}

