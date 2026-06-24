package zarošana;
import java.util.Scanner;

public class Zarošana {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Mēnesis: ");
        int m = sc.nextInt();
        
        if(m > 12||m < 1){
            System.out.println("Nepareiza vērtība!");
            return;
        }
        
        System.out.println("0 -> if comanda; 1 -> switch comanda;");
        int index = sc.nextInt();
        
        if(index == 0){
            if(m < 3){
                System.out.println("Ziema");
            }
            else if(m < 6){
                System.out.println("Pavasaris");
            }
            else if(m < 9){
                System.out.println("Vasara");
            }
            else if(m < 12){
                System.out.println("Rudens");
            }
            else{
                System.out.println("Ziema");
            }
        }
        else if(index == 1){
            switch(m){
                case 1: case 2: case 12:
                    System.out.println("Ziema");
                    break;
                case 3: case 4: case 5:
                    System.out.println("Pavasaris");
                    break;
                case 6: case 7: case 8:
                    System.out.println("Vasara");
                    break;
                case 9: case 10: case 11:
                    System.out.println("Rudens");
                    break;
                default:
                    System.out.println("Error");
                    break;
            }
        }
        else{
            System.out.println("Nepareiza vērtība!");
        }
    }
    
}
