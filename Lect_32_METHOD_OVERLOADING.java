// public class Lect_32_METHOD_OVERLOADING {
//     void sub(int a, int b){
//         System.out.println("substract two numbers: " + (a-b));
//     }
//     void sub(int a, int b, int c){
//         System.out.println("substract:  " + (a-b-c));
//     }
//     public static void main(String[] args) {
//        Lect_32_METHOD_OVERLOADING obj = new Lect_32_METHOD_OVERLOADING();
//        obj.sub(18, 11); 
//        obj.sub(18, 6, 5);
//     }
// }





public class Lect_32_METHOD_OVERLOADING {
    void add(int a, int b){
        System.out.println("Add two numbers: " + (a+b));
    }
    void add(String a, String b, String c){
        System.out.println("MY NAME:  " + a + " " + b + " " + c);
    }
    public static void main(String[] args) {
       Lect_32_METHOD_OVERLOADING obj = new Lect_32_METHOD_OVERLOADING();
       obj.add(18, 11); 
       obj.add("Sachin", "kumar", "vishwakarma");
    }
}--