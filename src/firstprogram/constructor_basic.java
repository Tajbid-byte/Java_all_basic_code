package firstprogram;
class Car{
    String name;
    String model;
    int year;
//create default constructor
    public Car(){
        this.name="unknown";
        this.model="unknown";
        this.year=0;
        System.out.println("I am deafault constructor");
    }
//create parameterized constructor
    public Car(String name,String model,int year){
        this.name=name;
        this.model=model;
        this.year=year;
        System.out.println("I am parametrized constructor");

    }
    //create overloading constructor
    public Car(String name){
        this.name=name;
        this.model="Audi";
        this.year=0;
        System.out.println("I am overloading constructor");


    }

    public void display(){
        System.out.println("name="+name);
        System.out.println("model="+model);
        System.out.println("year="+year);

    }
}

public class constructor_basic {

    public static void main(String[]args){

 Car c=new Car();
 c.display();
 Car c1=new Car("BMW","yutlk",2024);
 c1.display();
 Car c2=new Car("marcedes");
 c2.display();


    }
}
