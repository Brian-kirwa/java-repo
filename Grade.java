import java.util.*;
public class Grade{
    public static void main(String[] args){
     int[] scores=new int[10];//decalres an array that hold 10 elements
     int score=0;
     int count=0;
     int total=0;
     final int QUIT=999;
     final int  MAX=10;
     Scanner input=new Scanner(System.in);
     System.out.print("Enter quiz score or "+QUIT+" to quit>>");
     score=input.nextInt();

     while(score!=  QUIT){//within the loop the entered score is placed in the score array,the score is added to the running total,and count of scores entered is incremented
        scores[count]=score;
        total+=scores[count];
        ++count;
        if(count==MAX)
        //if thr score just entered is first 10,and score =999 and the loop ends,otherwise the user is prompted
        //for the next score
        //while the loop continuously checks to ensure that user has not entered 999 to stop
        //when the loop eventually end,count calls the number of scores entered
        //the variable count then can be used to control the output loop and to calculate the average score
        score=QUIT;
    
     else{
        System.out.print(" Enter next quiz or"+QUIT+"to quit>>");
        score=input.nextInt();
     }
     }
System.out.println("The scores entered were: \n");
for(int x=0; x<count; ++x)
System.out.print(scores[x] +"\n");
if (count!=0)
System.out.println("\n The average is "+(total *1.0/count) );
else
System.out.println("No scores were entered");
    }
}