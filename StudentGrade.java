import java.util.Scanner;
public class StudentGrade{


public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int marks=0;
    System.out.println("Enter the marks of the student:");
    marks=sc.nextInt();
    if(marks>=90){
        System.out.println("Grade:A");
    }else if(marks<90&&marks>=75){
        System.out.println("Grade:B");
    }else if(marks<75&&marks>=60){
        System.out.println("Grade;C");
    }else if(marks<60&&marks>=50){
        System.out.println("Grade:D");
    }else{
        System.out.println("Grade : Sorry your Failed");
    }
    sc.close();


}
}