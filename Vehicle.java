class main{
    void run(){System.out.println("Vehicle is running");}
}
 

class Bike extends main{
    void run(){System.out.println("Bike is running safely");}

}

public class Vehicle {
    public static void main(String args[]){
        Bike obj = new Bike();
        obj.run();
        
    }


    
}
