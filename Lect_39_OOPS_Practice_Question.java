 /*
class Employee{
    String name ;
    int salary;
    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
        name = n;
    }
}
public class Lect_37_OOPS_Practice_Questions{
    public static void main (String[]args){
Employee e1 = new Employee();
e1.setName("Harry");
System.out.println(e1.getName());
e1.salary =20000;
System.out.println(e1.getSalary());
    }
}
*/
/* 
class CellPhone{
    public void ring(){
        System.out.println("Ringing...");
    }
    public void vibrate(){
        System.out.println("Vibrating...");
    }
    public void callFriend(){
        System.out.println("Calling Harry...");
    }
}
public class Lect_37_OOPS_Practice_Question{
    public static void main(String[] args){
        CellPhone myPhone = new CellPhone();
        myPhone.ring();
        myPhone.vibrate();
        myPhone.callFriend();
    }
}
*/
/* 
class square{
    int side;
    public int area (){
        return side * side;
    }
    public int perimeter (){
        return 4*side;
    }
 public int getSide(){
    return side;
}
 public void setSide(int s){
   side = s;
 }
}
class Lect_37_OOPS_Practice_Questions{
    public static void main(String[] args){
        square s = new square();
s. setSide(5);
System.out.println(s.getSide());
System.out.println(s.area());
System.out.println(s.perimeter());
}
}
*/
/* 
class Rectangle{
    int Length;
    int Breadth;
    public int area(){
        return Length*Breadth;
    }
    public int perimeter(){
        return 2*(Length + Breadth);
    }
    public int getLength(){
        return Length;
    } 
    public int getBreadth(){
        return Breadth;
    }
    public void setLength(int l){
        Length = l;
    }
    public void setBreadth(int b){
        Breadth = b;
    }

}
public class Lect_37_OOPS_Practice_Question{
    public static void main(String[] args) {
     Rectangle r = new Rectangle();
     r.setLength(2);
     r.setBreadth(3);
     System.out.println("Length= " + r.getLength());
     System.out.println("Breadth= " +r.getBreadth());
     System.out.println("Area= "+ r.area());
     System.out.println("Perimeter= " + r.perimeter());
    }
 }
*/
 
class Circle{
    double radius;
    public double area (){
        return Math.PI * radius *radius;
    }
    public double perimeter (){
        return 2*Math.PI*radius;
    }
 public double getRadius(){
    return radius;
}
 public void setRadius(double r){
   radius = r;
 }
}
class Lect_37_OOPS_Practice_Questions{
    public static void main(String[] args){
        Circle r = new Circle();
r. setRadius(5);
System.out.println(r.getRadius());
System.out.println(r.area());
System.out.println(r.perimeter());
}
}








/* 
class Game {
String hit;
String run;
String shoot;
public void hit(){
    System.out.println("Hitting the enemy");
}
public void run(){
    System.out.println("Running from the enemy");
}
public void shoot(){
    System.out.println("Shooting the enemy");
}
    
}
public class Lect_37_OOPS_Practice_Question {
    public static void main(String[] args) {
       Game g = new Game();
       g.hit();
       g.run();
       g.shoot(); 
    }
}
*/