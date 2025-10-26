import java.util.Scanner;

class Student {
    String en;
    String name;

    public Student(String en, String name) {
        this.en = en;
        this.name = name;
    }

    public void display() {
        System.out.println("name = " + this.name);
        System.out.println("enrollment no. = " + this.en);
    }

}

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number of students: ");
        int n = sc.nextInt();
        Student[] s = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of " + (i + 1) + " student: ");
            String name = sc.next();
            System.out.print("Enter enrollment number of " + (i + 1) + " student: ");
            String en = sc.next();
            s[i] = new Student(en, name);
            System.out.println();
        }
        for (int i = 0; i < n; i++) {
            s[i].display();
            System.out.println();
        }
        sc.close();
    }
}
