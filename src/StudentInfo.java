import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {
        System.out.println("Enter full name");
        Scanner sc = new Scanner(System.in);
        String fullName = sc.nextLine();
        System.out.println("Enter index Number");
        String index = sc.nextLine();
        System.out.println("Enter age");
        int age = sc.nextInt();
        System.out.println("Enter gender");
        String gender = sc.next();
        System.out.println("Enter Department");
        String department = sc.nextLine();sc.nextLine();
        System.out.println("Enter Level");
        int level = sc.nextInt();
        System.out.println("Enter GPA");
        double gpa = sc.nextDouble();

        String adultStatus = (age >= 18) ? "YES" : "NO";
        String academicClass; if (gpa >= 3.5) {
            academicClass = "FIRST CLASS";
        } else if (gpa >= 3.0) {
            academicClass = "SECOND CLASS UPPER";
        } else if (gpa >= 2.5) {
            academicClass = "SECOND CLASS LOWER";
        }else if (gpa>=1.5){
            academicClass="PASS";
        }else {
            academicClass = "FAIL";
        }
        System.out.println("============STUDENT PROFILE===========");
        System.out.println("Full name: " + fullName);
        System.out.println("Index Number: " + index);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);











    }


}
