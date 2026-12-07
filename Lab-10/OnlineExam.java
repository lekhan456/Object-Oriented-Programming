import java.util.Scanner;

// Enumeration
enum Result {
    PASS, FAIL, ABSENT
}

// Student class
class Student {
    String USN;
    String Name;
    Integer Marks; // Wrapper class
    Result status;

    // Method to calculate result
    void calculateResult() {
        // Unboxing
        int m = Marks;

        if (m == -1) {
            status = Result.ABSENT;
        } 
        else if (m >= 40) {
            status = Result.PASS;
        }                                                                                                                                                                                                                                                                                
        else {
            status = Result.FAIL;
        }
    }

    // Method to display result
    void displayResult() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result: " + status);
    }
}

// Main class
public class OnlineExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Enter USN: ");
        s.USN = sc.nextLine();

        System.out.print("Enter Name: ");
        s.Name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int m = sc.nextInt();

        // Autoboxing
        s.Marks = m;

        // Calculate and display result
        s.calculateResult();
        s.displayResult();

        sc.close();
    }
}