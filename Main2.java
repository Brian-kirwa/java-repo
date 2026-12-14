import java.util.*;
public class Main2 {
    public static void main(String[] args){
    
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();

        Habari habari1=new Habari("ford","red");
        Habari habari2=new Habari("toyota","Blue");  
        Habari habari3=new Habari("mustang","yellow");

        //habari.isRunning=true;
        //System.out.println("The name of the car is "+habari1.model+ " and the age is "+habari1.color);
        //System.out.println("The name of the car is "+habari2.model + " and the age is "+habari2.color);

        //habari1.start();
        //habari2.start();
        //habari3.start();  

        Habari[] habaris={habari1,habari2,habari3};

        for(int i=0;i<habaris.length;i++){
            habaris[i].start();
        }





        //habari.start();


        
    }
}
