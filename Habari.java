public class Habari{
    String model;
    //int color;

    
    
    ;
    //int year=2020;
    String color;
    boolean isRunning=false;

    Habari(String model,String color){
       // System.out.println("You have created a new object");
        this.model=model;
        this.color=color;
        //this.gpa="not provided";
    }
    void start(){
        System.out.println("You start an engine "+this.color+" "+this.model);
    }
     void stop(){
        System.out.println("You stop an "+this.color + " " + this.model);
    }
}