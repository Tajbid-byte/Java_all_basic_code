package firstprogram;
//multiple method can have same name with multiple parameters
public class overloading {
    static int plusmethod(int x ,int y){
        return x+y;
    }

    static double plusmethod(double x,double y){
        return x+y;
    }

public static void main(String[]args){

    int num_1=plusmethod(10,20);
    double num_2=plusmethod(10.5,9.5);

    System.out.println("1st one is :" +num_1);
    System.out.println("2nd one is :" +num_2);

}

}
