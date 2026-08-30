/* 
A constructor looks very similar to a method, but there are some important differences.
Compare them =
Constructor:
class Student {
    Student() {
        System.out.println("Constructor called");
    }
}
Method:
class Student {
    void show() {
        System.out.println("Method called");
    }
}
They both have { } and can contain statements, so they look similar.

🔑 Main differences

Constructor              Method

Same name as class          Can have any valid name.
No return type              Has a return type (void, int, etc.)
Called automatically        You normally call it yourself.
when object is created   
Used to initialize objects   Used to perform an action
Student()                   void show()


Example

class Student {

    // Constructor
    Student() {
        System.out.println("Object created");
    }

    // Method
    void show() {
        System.out.println("Hello Sachin");
    }
}

public class Main {
    public static void main(String[] args) {

        Student s = new Student();  // Constructor automatically called

        s.show();                   // Method called manually
    }
}
Output:
Object created
Hello Sachin
*/
