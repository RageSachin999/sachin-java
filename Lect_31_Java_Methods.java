// A method is a block of code that performs a specific task.

//  Syntax: 
//             returnType methodName(){
//             }
//  eg:   void send(){
//     system.out.lprintln(" Hello")
//  }
// Types: 1.> Methods without return value 
//        2.> Methods with return value
//        3.> method with parameters



        //  1.> Methods without return value 

// public class Lect_31_Java_Methods {
//     void sendmsg(){
//         System.out.println("I Love You");
//     }
//     public static void main(String[] args) {
//        Lect_31_Java_Methods obj = new Lect_31_Java_Methods();
//        obj.sendmsg(); 
//     }
// }
    



        // 2.> Methods with return value

// public class Lect_31_Java_Methods {
//     int add(){
//     int a = 9;
//     int b = 4;
//     return a+b;
//     }
//     public static void main(String[] args) {
//         Lect_31_Java_Methods obj = new Lect_31_Java_Methods();
//         int result = obj.add();
//         System.out.println("Sum= " + result);
//     }
// }



        //  3.> method with parameters

public class Lect_31_Java_Methods {
    void multiple(int a, int b){
        System.out.println("Multiple = "+ (a * b));
    }
    public static void main(String[] args) {
        Lect_31_Java_Methods obj = new Lect_31_Java_Methods();
        obj.multiple(7, 8);
        obj.multiple(12, 6);
    }
}