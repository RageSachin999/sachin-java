// What is Varargs?

// Varargs (Variable Arguments) allow a method to accept any number of arguments of the same type.
// Instead of writing many overloaded methods like:

// static int sum(int a, int b) {
//     return a + b;
// }
// static int sum(int a, int b, int c) {
//     return a + b + c;
// }
// static int sum(int a, int b, int c, int d) {
//     return a + b + c + d;
// }

// You can write just one method:


// static int sum(int... arr) {
//     int result = 0;

//     for (int a : arr) {
//         result += a;
//     }

//     return result;
// }
// Syntax:

// returnType methodName(dataType... variableName) {
//     // code
//     // code
// }


// public  class Lect_33_Varags{
//  static int sum(int...arr){
//     int result =0;

//     for  (int a : arr){
//     result = result + a;
//  }
//     return result;
//  }
// public static void main(String[] args) {
//     System.out.println("The sum is:" + sum(4, 6));
//      System.out.println("The sum is:" + sum(9, 81));
//       System.out.println("The sum is:" + sum(3, 47));
//        System.out.println("The sum is:" + sum(4, 26));
// }
// }

 // Question :- Write a function to find average of a set of numbers as arguments?


public  class Lect_33_Varags{
   static int Average(int...numbers){
      int sum = 0;
 //     int avg = 0;
      for (int a: numbers){
         sum += a;
      }
      double avg = (double) sum/numbers.length;
      return (int) avg;
   }
   public static void main(String[] args) {
      System.out.println(Average(10,10));
      System.out.println(Average(8, 8));
      System.out.println(Average(7, 7));
   }
}