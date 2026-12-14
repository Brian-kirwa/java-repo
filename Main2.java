import java.util.*;
public class Main2 {
    public static void main(String[] args){
    
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();

        Habari habari1=new Habari("ford",20,22.04);
        Habari habari2=new Habari("toyota",25,23.5);   

        //habari.isRunning=true;
        System.out.println("The name of the car is "+habari1.name);
        System.out.println("The name of the car is "+habari2.name);

        habari1.start();
        habari2.start();




        //habari.start();


        
    }
}
