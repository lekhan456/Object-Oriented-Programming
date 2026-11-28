import java.util.Scanner;

class Student {
    String USN, Name;
    Scanner sc = new Scanner(System.in);

    void accept() {
        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student s[] = new Student[n];

        for (int i = 0; i < n; i++) {
            s[i] = new Student();
            System.out.println("\nEnter details of Student " + (i + 1));
            s[i].accept();
        }

        System.out.println("\nStudent Details:");

        for (int i = 0; i < n; i++) {
            s[i].display();
            System.out.println();
            System.out.println("Lekhan K.M (1WN25CS123)\n");

        }
    }
}