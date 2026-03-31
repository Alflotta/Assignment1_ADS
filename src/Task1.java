import java.util.Scanner;
public class Task1 {
    public static int squ(int n) {
        if (n <= 0) return 0;
        int result = n * n;
        return result + squ(n - 1);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(squ(n));
    }
}
