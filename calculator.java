import java.util.*;
public class calculator{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter operation: (1.+   2.-   3.*   4./   5.%)" );
        int ch = sc.nextInt();
        switch(ch){
            case 1:
                System.out.println("The sum is: " + (a + b));
                break;
            case 2:
                System.out.println("The difference is: " + (a - b));
                break;
            case 3:
                System.out.println("The product is: " + (a * b));
                break;
            case 4:
                if(b ==0){
                    System.out.println("Division by Zero error!!");
                    break;
                }
                else{
                System.out.println("The quotient is: " + (a / b));
                break;
                }
            case 5:
                if(b ==0){
                    System.out.println("Division by Zero error!!");
                    break;
                }
                else{
                    System.out.println("The remainder is: " + (a % b));
                    break;
                }
            default:
                System.out.println("Invalid choice enter (1-5)");
        }
        sc.close();


    }
}