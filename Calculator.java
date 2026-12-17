
import java.util.Scanner;

public class Calculator{
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double res=0;
        System.out.println("===================");
        System.out.println("  Java Calculator  ");
        System.out.println("===================");
        System.out.println("");
        System.out.print("Enter first number:");
        double first = sc.nextDouble();
        System.out.print("Enter second number:");
        double second = sc.nextDouble();
        System.out.println("");
        System.out.print("Choose an operation:");
        System.out.println("");
        System.out.println("1.Addition(+)");
        System.out.println("2.Subtraction(-)");
        System.out.println("3.Multiplication(*)");
        System.out.println("4.Division(/)");
        System.out.println("5.Modulus(%)");
        System.out.println("");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        sc.close();
        System.out.println("");
        switch (choice) {
    case 1:
        res = add(first,second);
         System.out.println("-------------------");
        System.out.println("Result:"+ res);
        System.out.println("-------------------");
        break;

    case 2:
        res = sub(first,second);
         System.out.println("-------------------");
        System.out.println("Result:"+ res);
        System.out.println("-------------------");
        break;

    case 3:
        res = mul(first,second);
         System.out.println("-------------------");
        System.out.println("Result:"+ res);
        System.out.println("-------------------");
        break;

    case 4:
        if(second!=0){
            res = div(first,second);
         System.out.println("-------------------");
        System.out.println("Result:"+ res);
        System.out.println("-------------------");}
        else
            System.out.println("Error");
        
        break;
    case 5:
        if(second!=0){
            res = mod(first,second);
        System.out.println("-------------------");
        System.out.println("Result: "+ res);
        System.out.println("-------------------");}
        else
            System.out.println("Error");
         
        break;
    default:
        System.out.println("Unmatched choice.");
}
       
    }
    public static double add(double x,double y){
        return x+y;
            
    }
    public static double sub(double x,double y){
        return x-y;
            
    }
    public static double mul(double x,double y){
        return x*y;
            
    }
    public static double div(double x,double y){
        return x/y;
            
    }
    public static double mod(double x,double y){
        return x%y;
            
    }
}