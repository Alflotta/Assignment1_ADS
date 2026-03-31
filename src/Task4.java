import java.util.Scanner;
public class Task4 {
    public static void seq(int n, Scanner sc) {
        if (n == 0) return;
        int a = sc.nextInt();
        seq(n - 1, sc);
        System.out.print(a + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        seq(n, sc);
    }
}