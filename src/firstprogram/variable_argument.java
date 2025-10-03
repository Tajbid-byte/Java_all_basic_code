package firstprogram;

public class variable_argument {

    static int sum(int...arr){
        int result=0;
        for(int a:arr){
            result=result+a;
        }
        return result;
    }

    public static void main(String[]args){

        System.out.println(sum(1,2,3,4,5));
        
    }

}
