package gariegadi;
import java.util.Scanner;

public class GarieGadi {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ievadīt gada skaitli: ");
        int g = sc.nextInt();
        
        if(g == 0){
            System.out.println("Kļūda! Ievadi skaitli, kas nav nulle!");
        }
        
        if(g%4000 == 0) Iss();
        else if(g%400 == 0) Gars();
        else if(g%100 == 0) Iss();
        else if(g%4 == 0) Gars();
    }
    
    static void Gars(){
        System.out.println("Garais gads.");
    }
    
    static void Iss(){
        System.out.println("Īsais gads.");
    }
}
