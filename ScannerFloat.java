import java.util.Scanner;

public class ScannerFloat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1");
        float a = sc.nextFloat();
        System.out.println("Enter number 2");
        float b = sc.nextFloat();
        float sum = a +b;
        System.out.println("The sum of these two number is: ");
        System.out.println(sum);

    }
    
}
