import java.util.*;
public class Main2 {
    public static void main(String[] args){
    
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();

        Habari habari1=new Habari("ford",20);
        Habari habari2=new Habari("toyota",25);   

        //habari.isRunning=true;
        System.out.println("The name of the car is "+habari1.name + " and the age is "+habari1.age);
        System.out.println("The name of the car is "+habari2.name + " and the age is "+habari2.age);

        habari1.start();
        habari2.start();




        //habari.start();


        
    }
}
