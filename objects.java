import java.util.*;
public class objects {
    public static void main(String args[]){
        Pen p1 = new Pen("Sathvik");
        p1.color = "Blue";
        // System.out.println(p1.color);
        // System.out.println(p1.Customer);
        // System.out.println(p1.getbrand());
        // BankAccount b1 = new BankAccount();
        // b1.setpassword();
        


    //Polymorphism------->Overloading method

        // Constructor c1 = new Constructor(); //Non-Parameterised Constructor
        // Constructor c2 = new Constructor("Sathvik"); //Parameterised Constructor
        // c2.marks[0] = 100;
        // c2.marks[1] = 90;
        // c2.marks[2] = 95;
        // Constructor c3 = new Constructor(c2); //Copy Constructor
        // c2.name = "S";
        // System.out.println(c2.name);
        // System.out.println(c3.name);

        // c2.marks[1] = 95;
        // //Shallow Copy
        // for(int i = 0;i<c3.marks.length;i++){
        //     System.out.println(c3.marks[i]);
        // }

        // //DeepCopy
        // Constructor c4 = new Constructor(c3,"S");
        // c3.marks[1] = 100;
        //  for(int i = 0;i<c4.marks.length;i++){
        //     System.out.println(c4.marks[i]);
        // }

        //Inheritance--------------------------------------------------------------------
        Baby b = new Baby();
            //Polymorphism ------>Overriding method
        b.move();
            //Abstraction
        b.breathe();

        //super() keyword
        Human h = new Human();
        System.out.println(h.color);

        //Interface----total abstraction
        // Queen q = new Queen();
        // q.move();
        // //Interface-----multiple inheritance
        // q.work();

        




    }
    
}

abstract class LivingThing{
    void breathe(){
        System.out.println("Breathes");
    };
    String color;
    abstract void move();
}

class Human extends LivingThing{
    void move(){

        System.out.println("Use 2 Legs");
    }
    Human(){
        super.color = "white";
        System.out.println("Human");
    }
}

class Baby extends Human{
    Baby(){
            super(); //default
        System.out.println("Baby");
    }
    @Override
    void move(){
        System.out.println("Uses both knees ");
    } 

}


 interface chess {
    
     void move();
    
}

interface real{
    void work();
}

class Queen implements chess,real{
    public void move(){
        System.out.println("Moves up, down, diagonal (upto all direction)");
    }
    public void work(){
        System.out.println("Make King Happy :)");
    }

}

class Constructor{
    String name;
    int marks[];
    Constructor(){
        System.out.println("Hello");
    }
    Constructor(String name){
        this.name = name;
        marks = new int[3];
    }
    //Shallow Copy
    Constructor(Constructor c2){
        this.name = c2.name;
        marks = new int[3];
        this.marks = c2.marks;
    }
    Constructor(Constructor c3, String name){
        marks = new int[3];
        for(int i = 0;i<marks.length;i++){
            this.marks[i] = c3.marks[i];
        }
    }
}

class BankAccount{
    String user;
    private String password = "abc";

    void setpassword(){
        System.out.print("Enter the Current Password : ");
        Scanner sc = new Scanner(System.in);
        String temp = sc.nextLine();
        if(password.equals(temp)){
            System.out.print("Reset Password : ");
            this.password = sc.nextLine();
            System.out.println("The New Password is : "+this.password);
        }
        else{
            System.out.println("Incorrect Password");
        }
    }
}

class Pen{
        String color;
        int tipsize;
        private String company = "MONTEX";
        String Customer;

        Pen(String Customer){
            this.Customer = Customer;
        }
        String getbrand(){
            return this.company;
        }
        void settipsize(int tipsize){
            this.tipsize = tipsize;
        }
        void setcolor(String color){
            this.color = color;
        }
        
    }
