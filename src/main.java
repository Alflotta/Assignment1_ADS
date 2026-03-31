import java.util.Scanner;

public class main {
    /* Task1
    public static int squ(int n){
        if (n <= 0 ) return 0;
        int result=n*n;
        return result+squ(n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(squ(n));
    }
    task2
    public static int sum(int[] arr){
        int total = 0;
        for (int i=1; i<arr.length ;i++){
            total+=arr[i];
        }
        return total;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(sum(arr));
    }

     Task3
    public static int power(int b, int n){
        if (n<0) return 0;
        int result = (int) Math.pow(b,n);
        return result += power(b, n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int n = sc.nextInt();
        System.out.println(power(b, n));
    }
    task4
     */
    public static void seq(int n){
        Scanner sc = new Scanner(System.in);
        if (n==0) return;
        int a = sc.nextInt();
        seq(n-1);
        System.out.print(a+" ");
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        seq(n);
        }
    }
