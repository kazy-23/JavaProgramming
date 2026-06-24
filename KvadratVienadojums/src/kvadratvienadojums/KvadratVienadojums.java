package kvadratvienadojums;
import java.util.Scanner;

public class KvadratVienadojums {

    public static void main(String[] args) {
        //Input
        Scanner inpt = new Scanner(System.in);
        System.out.println("a = ");
        double a = inpt.nextDouble();
        System.out.println("b = ");
        double b = inpt.nextDouble();
        System.out.println("c = ");
        double c = inpt.nextDouble();
        System.out.println(a + "x^2" + " + " + b + "x" + " + " + c + " = 0");
        
        //Aprēķins
        double d = Math.pow(b, 2) - 4*a*c;
        
        //Sakņu skaita pārbaude
        if(d < 0){
            System.out.println("Nav sakņu!");
        }
        else{
            //Sakņu aprēķins
            double x1 = (- b + Math.sqrt(d))/(2*a);
            double x2 = (- b - Math.sqrt(d))/(2*a);
            
            System.out.println("x1 = " + x1 + "; x2 = " + x2);
        }
    }
    
}
