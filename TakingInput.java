import java.util.*;
public class MSJC08_Takinginput {
    public static void main(String [] args){
        System.out.println("Taking input from user");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number 1");
        float a = sc.nextFloat();
        System.out.println("Enter number 2");
        float b = sc.nextFloat();
        System.out.println("Enter number 3");
        float c = sc.nextFloat();
        System.out.println("Enter number 4");
        float d = sc.nextFloat();
        System.out.println("Enter number 5");
        float e = sc.nextFloat();
        Float Percentage = (a+b+c+d+e)/500*100;
        System.out.print("The percentage of student =  ");
        System.out.print(Percentage);
        System.out.print("%");
    }
    }
