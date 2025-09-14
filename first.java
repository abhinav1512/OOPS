package OOPS;
// Class
class pen{
    String color;
    String type;
    public void write(){
        System.out.println("You can write something:");
    }
     
    public void printcolor(){
        System.out.println(this.color);
    }
}

// class 2

class Student{
     String name;
     int age;

     public void printinfo(){
        System.out.println(this.name);
         System.out.println(this.age);
     }
}

public class first {
     public static void main(String[] args) {
        //Object

        Student s1 =new Student();
        Student s2 = new Student();
        s1.name ="Abhinav";
        s1.age= 24;
        s2.name="Abhishek";
        s2.age = 25;
        s1.printinfo();
        s2.printinfo();
    //     pen pen1 = new pen();
    //     pen1.color  = " RED";
    //     pen1.type = " BAll";

    //     pen pen2 = new pen();
    //     pen2.color = "Blue";
    //     pen2.type = " GEl";



    //   //Method Recall
    //     pen1.write();
    //     pen1.printcolor();
    //     pen2.printcolor();

     }
}
