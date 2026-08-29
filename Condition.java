import java.util.Scanner;
public class Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks");
        int marks = sc.nextInt();
        if (marks>24) {
            System.out.println("you are pass");
        } 
        else {
        System.out.println("Failed");   
        }
    }
}
