import java .util.*;

public class Grade {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println ("Enter marks of 5 subjects(0 - 100): ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();
        int total = m1 + m2+ m3 + m4+ m5;
        float per = (total/5.0f);
        System.out.println("Total marks : "+ total);
        System.out.println("Percentage :"+ per);
        if(m1> 100|| m2> 100 || m3> 100|| m4> 100 || m5>100|| m1<0|| m2< 0|| m3 <0|| m4 <0|| m5 <0){
            System.out.println("Invalide marks entered");
        }
        else if (m1<33  || m2 <33 || m3 <33|| m4<33|| m5 <33){
            System.out.println("Grade = Fail");
        } 
        else if(per >=90){
            System.out.println("Grade = A");
         }
        else if(per >=80){
            System.out.println("Grade = B");

        }
        else if(per >=70){
            System.out.println("Grade = C");  
        }
        else if(per >=60){
            System.out.println("Grade = D");

        }
        else {
            System.out.println("Grade = F");

        }
        sc.close();
    }
}

