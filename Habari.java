public class Habari{
    String name;
    int age
    
    
    
    
    
    ;
    //int year=2020;
    String gpa;
    boolean isRunning=false;

    Habari(String name,int age){
        System.out.println("You have created a new object");
        this.name=name;
        this.age=age;
        this.gpa="not provided";
    }
    void start(){
        System.out.println("You start an engine"+this.name);
    }
     void stop(){
        System.out.println("You stop an engine"+this.name);
    }
}