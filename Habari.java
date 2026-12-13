public class Habari{
    String name="ford";
    int age=20;
    //int year=2020;
    double gpa=22.04;
    boolean isRunning=false;

    Habari(String name,int age,double gpa){
        System.out.println("You have created a new object");
        this.name=name;
        this.age=age;
        this.gpa=gpa;
    }
    void start(){
        System.out.println("You start an engine"+this.name);
    }
     void stop(){
        System.out.println("You stop an engine"+this.name);
    }
}