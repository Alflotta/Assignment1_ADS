import java.util.Scanner;
public class Main {


    /* All recursive methods in this program use O(n) space because
    each method creates n recursive calls on the stack

    Task1
    Time Complexity: O(n), because the function makes one recursive call for
    each value from n down to 1, so the total number of recursive calls is n

     */
    public static int squ(int n) {
        if (n <= 0) return 0;
        int result = n * n;
        return result + squ(n - 1);

    }
    /* Task2
    Time Complexity: O(n), because the function processes each
    element of the array once
     */
    public static int sum(int[] arr) {
        int total = 0;
        for (int i = 1; i < arr.length; i++) {
            total += arr[i];
        }
        return total;

    }

    /* Task3
   Time Complexity: O(n), because the function makes one
   recursive call for each value from n down to 0
     */
    public static int pow(int b, int n){
        if (n == 0) return 1;
        return b * pow(b, n - 1);
    }
    /*
    Time Complexity: O(n^2), because the function calls itself n times,
    and each call also computes power(b, n) which takes O(n) time
     */
    public static int spow(int b, int n){
        if (n == 0) return 1;
        return pow(b, n) + spow(b, n - 1);
    }
    /*Task4
    Time Complexity: O(n), because the function
    reads and prints each number once */
    public static void seq(int n, Scanner sc) {
        if (n == 0) return;
        int a = sc.nextInt();
        seq(n - 1, sc);
        System.out.print(a + " ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /* First input = task number
           1) sum of squares, input: n
           2) sum of array elements, input: n, then n elements
           3) sum of powers, input: b n
           4) reverse sequence, input: n, then n elements */
        int task = sc.nextInt();

        switch (task) {
            case 1:
                int n1 = sc.nextInt();
                System.out.println(squ(n1));
                break;

            case 2:
                int n2 = sc.nextInt();
                int[] arr = new int[n2];
                for (int i = 0; i < n2; i++) {
                    arr[i] = sc.nextInt();
                }
                System.out.println(sum(arr));
                break;

            case 3:
                int b = sc.nextInt();
                int n3 = sc.nextInt();
                System.out.println(spow(b, n3));
                break;

            case 4:
                int n4 = sc.nextInt();
                seq(n4, sc);
                break;

            default:
                System.out.println("Invalid task number");
        }

        sc.close();
    }
}




