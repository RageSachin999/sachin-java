import java.util.Scanner;

public class To_Find_Prime_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
        for ( int j = 1; j <= 3; j++){
        System.out.println("Enter a number");
        int n = sc.nextInt();
        boolean isPrime = true;
        if(n <= 1){
           isPrime = false;
        }else{
            for(int i = 2; i <= n/2; i++ ){
            if( n % i == 0 ){
                isPrime = false;
                break;
            }
         }
     }
     if (isPrime){
        System.out.println(n + " is a prime number");
     }else{
        System.out.println(n + " is not a Prime number");
     }
        } 
        System.out.println("Do u want to check another number? (yes/no): ");{
            String choice = sc.next();
            if(choice.equalsIgnoreCase(" no") ){
            break;
        }
        }
    }
      sc.close();
    }
}
