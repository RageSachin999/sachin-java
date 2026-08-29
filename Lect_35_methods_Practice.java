//                 Problem no. 1  Table


// public class Lect_35_methods_Practice{
//     static void  Table(int n){
//         for(int i =1; i<10; i++){
//             System.out.format("%d X %d = %d\n",n, i, n*i);
//         }
//     }
//         public static void main(String[]args){
//             Table(4);
//         }
//     }

//                Problem no. 2 Pattern 

// public class Lect_35_methods_Practice{
//     static void Pattern  (int n){
//         for(int i =0; i<n; i++){
//             for(int j =0; j<i+1; j++){
//             System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//         public static void main(String[]args){
//             Pattern (5);
//         }
//     }
//
//             

//             Problem no. 3  PatternRecursion

//   public class Lect_35_methods_Practice{
//     static void PatternRecursion (int n){
//     if(n > 0){
//       PatternRecursion(n - 1);
//         for(int i =0; i<n; i++){
//             System.out.print("*");
//             }
//             System.out.println();
//         }
//         }
//         public static void main(String[]args){
//             PatternRecursion (5);
//         }
//     }


//             Problem no. 3 Reverse Pattern 

// public class Lect_35_methods_Practice{
//     static void Pattern  (int n){
//         for(int i =n; i>=1; i--){
//             for(int j =1; j<=i; j++){
//             System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//         public static void main(String[]args){
//             Pattern (10);
//         }
//     }
//
//
//
//           Problem no. 4 Reverse PatternRecursion 


// public class Lect_35_methods_Practice{
//     static void PatternRecursion  (int n){
//    if(n == 0){
//     return;
//     }
//         for(int i =1; i<=n; i++){
//             System.out.print("*");
//             }
//             System.out.println();
//             PatternRecursion(n - 1);
//         }
    
//         public static void main(String[]args){
//             PatternRecursion (10);
//         }
//     }





//             Problem no. 5 sum of natural number


//  public class Lect_35_methods_Practice{
//    static int sumRec(int n){
//     if (n==1){
//         return 1;
//     }
//     return n + sumRec(n-1);
//    }
// public static void main(String[] args) {
//     int c = sumRec(77);
//     System.out.println(c);
// }

//  }


//           Problem no. 6 Fibonacci seriers 0,1,1,2,3,5,8,13,21,34


// public class Lect_35_methods_Practice{
//     static int seriers(int n ){
//         if(n == 1){
//             return 0;
//         }else if (n==2){                            if(n==1 || n==2){
//                                                        return n-1;
//                                                     }
//             return 1;
//         }
//         else{
//             return seriers(n-1) + seriers(n-2);
//         }
//     }
//     public static void main(String[] args) {
//         int c = seriers(5);
//         System.out.println(c);
//     }
// }


//               Problem no. 7 Celcius to degreee

// import java.util.Scanner;

// public class Lect_35_methods_Practice{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a celsius");
//         double c = sc.nextDouble();
//         System.out.println(c * 9/5 + 32 );
//     }
//  }

