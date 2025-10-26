import java.util.Scanner;

class Student {
    int id;
    int no_of_subjects_registered;
    int[] subject_code;
    int[] subject_credits;
    char[] grade_obtained;
    double spi;

    public Student(int id, int no_of_subjects_registered, int[] subject_code, int[] subject_credits,
            char[] grade_obtained) {
        this.id = id;
        this.no_of_subjects_registered = no_of_subjects_registered;
        this.subject_code = subject_code;
        this.subject_credits = subject_credits;
        this.grade_obtained = grade_obtained;
        this.spi = 0.0;
    }

    public void calculate_spi() {
        double total_credit = 0;
        double weighted_sum = 0;
        for (int i = 0; i < no_of_subjects_registered; i++) {
            int grade_point = getGradePoint(grade_obtained[i]);
            weighted_sum += grade_point * subject_credits[i];
            total_credit += subject_credits[i];
        }
        spi = weighted_sum / total_credit;
    }

    public void display_details() {
        System.out.println("Student ID: " + id);
        System.out.println("No of subjects registered: " + no_of_subjects_registered);
        System.out.println("Subject Codes: ");
        for (int i = 0; i < no_of_subjects_registered; i++) {
            System.out.println(subject_code[i]);
        }
        System.out.println("Grades Obtained: ");
        for (int i = 0; i < no_of_subjects_registered; i++) {
            System.out.println(grade_obtained[i]);
        }
        System.out.println("SPI: " + spi);
    }

    private int getGradePoint(char grade) {
        switch (grade) {
            case 'A':
                return 10;
            case 'B':
                return 8;
            case 'C':
                return 6;
            case 'D':
                return 4;
            case 'F':
                return 0;
            default:
                return 0;
        }
    }
}

public class p1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of student: ");
        int n = sc.nextInt();
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter student ID: ");
            int id = sc.nextInt();
            System.out.println("Enter number of subjects registered: ");
            int no_of_subjects_registered = sc.nextInt();

            int[] subject_code = new int[no_of_subjects_registered];
            int[] subject_credits = new int[no_of_subjects_registered];
            char[] grade_obtained = new char[no_of_subjects_registered];

            for (int j = 0; j < no_of_subjects_registered; j++) {
                System.out.println("Enter subject code " + (j + 1) + ": ");
                subject_code[j] = sc.nextInt();
                System.out.println("Enter subject credits " + (j + 1) + ": ");
                subject_credits[j] = sc.nextInt();
                System.out.println("Enter grade obtained " + (j + 1) + ": ");
                grade_obtained[j] = sc.next().charAt(0);
            }

            students[i] = new Student(id, no_of_subjects_registered, subject_code, subject_credits, grade_obtained);
            students[i].calculate_spi();
            students[i].display_details();
            System.out.println();
        }
        sc.close();
    }
}