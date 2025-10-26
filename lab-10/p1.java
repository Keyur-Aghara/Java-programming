import java.util.Scanner;

public class p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int n = sc.nextInt();
        int[] arr = new int[3];
        double total = 0;
        for (int i = 0; i < 3; i++) {
            System.out.println("enter marks of student " + (i + 1));
            arr[i] = sc.nextInt();
            total += arr[i];
        }
        double avg = total / n;
        System.out.println("average: " + avg);
        System.out.println("bye");
        sc.close();
    }
}