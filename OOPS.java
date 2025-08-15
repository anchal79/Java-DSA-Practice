// public class OOPS{
  
//   //public is  access specifier  
//   public static void main(String args[]){
//     Pen p1=new Pen();//created a pen object
//     p1.setcolour("blue");
//     p1.colour="yellow";
//     System.out.println(p1.colour);
//     p1.settip(5);
//     System.out.println(p1.tip);
//   }
// }

// class Pen{
//     String colour;
//     int tip;

//     void setcolour(String newcolour){
//         colour=newcolour;
//     }
//     void settip(int newtip){
//         tip=newtip;
//     }
// }....................................................................................................................

// public class OOPS{
//   public static void main(String args[]){
//    // naya student object with the helpof constructor , even if dont make cons java gets its own defalt cons but without initializaton
//   Student s1= new Student();
//   Student s2= new Student("anchal");
//   //System.out.println(s1.name);
//   Student s3=new Student(123);
//   //Student s4=new Stydent("aman",567);//this has no suitable cons made hance error 
//   }
// }

// class Student{
//   String name;
//   int roll;   //these are properties of student ...also getters and setters

//   //to inotia;ize student ..we make a constructor: which has no return type but its a function
//   Student(){
//     System.out.println("cons is called");
//   }
//   Student(String name){
//     this.name=name;
//   }
//   Student(int roll){
//     this.roll=roll;
//   }  
// } ..............................................................................................................

public class OOPS{
  public static void main(String args[]){
    // Fish shark=new Fish();  //obj created
    // shark.eat();   //function is called
    // shark.breathe();
    // shark.swim();
    Dog dobby =new Dog();
    dobby.eat();
    dobby.legs=4;
    System.out.println(dobby.legs);
  }
}

//base class
class Animal{
  String colour; //prop

  void eat(){
    System.out.println("eats");
  }

  void breathe(){
    System.out.println("breathes");
  }

}

// //derived class
// class Fish extends Animal{
//   int fins;

//   void swim(){
//     System.out.println("swims");
    
//   }
// } 

class Mammal extends Animal{
  int legs;
}

class Dog extends Mammal{
  String breed;
}