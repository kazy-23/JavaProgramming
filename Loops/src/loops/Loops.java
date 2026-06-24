package loops;
import java.util.Scanner;

public class Loops {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        
        System.out.println("Ievadi skaitli");
        a = sc.nextInt();
        System.out.println("Ievadi skaitli");
        b = sc.nextInt();
        
        if(a%2 != 0) a++;
        
        System.out.println("Pāra skaitļi:");
        
        for(int i = a; i <= b; i += 2){
            System.out.println(i + " ");
        }
    }
    
}
