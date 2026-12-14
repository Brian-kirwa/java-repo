import java.util.*;
public class Main2 {
    public static void main(String[] args){
    
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();

        //Habari habari1=new Habari("ford","red");
        //Habari habari2=new Habari("toyota","Blue");  
        //Habari habari3=new Habari("mustang","yellow");

        //habari.isRunning=true;
        //System.out.println("The name of the car is "+habari1.model+ " and the age is "+habari1.color);
        //System.out.println("The name of the car is "+habari2.model + " and the age is "+habari2.color);

        //habari1.start();
        //habari2.start();
        //habari3.start();  

        Habari[] habaris={new Habari("ford","red"),new Habari("toyota","Blue"),new Habari("mustang","yellow")};


        for(Habari habari:habaris){
            habari.color="green";
        }
        for(Habari habari:habaris){
            habari.start();
        }





        //habari.start();


        
    }
}
