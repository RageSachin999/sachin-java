class student{
    private String Password = "sachin123" ;
    void showPassword() {
        System.out.println(Password);
    }
}

public class Lect_40_Access_Modifiers {
    public static void main(String[] args) {
        student s = new student();
        s.showPassword();       //works because showPassword() is accessing Password from inside the student class.
        // System.out.println(s.password);  //would not work because Password is private
    }
}
