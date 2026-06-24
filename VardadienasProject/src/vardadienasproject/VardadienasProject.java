package vardadienasproject;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class VardadienasProject {

    public static void main(String[] args) {
        Vardadienas vd = new Vardadienas();
        vd.ReadData();
        Scanner sc = new Scanner(System.in);

        System.out.println("Ievadi 'v' , lai meklētu pēc vārda.");
        System.out.println("Ievadi 'd' , lai meklētu pēc datuma.");
        String method = sc.nextLine();

        if (method.equals("v")) {
            System.out.println("Vārds: ");
            String vards = sc.next();
            System.out.println("Meklējam: " + vards);
            System.out.println("-----------------------");
            System.out.println(vd.MekletVardu(vards));
        } else if (method.equals("d")) {
            try {
                System.out.println("Diena: ");
                int day = sc.nextInt();
                System.out.println("Mēnesis: ");
                int month = sc.nextInt();
                System.out.println("Meklējam: " + day + "." + month);
                System.out.println("-----------------------");
                System.out.println(vd.MekletDatumu(day, month)); 
            } catch (Exception e) {
                System.out.println("Nepareizi ievadīts datums!");
            }
        } else {
            System.out.println("Ievadi 'v' vai 'd'");
        }

    }

}

class Vardadienas {
    String[] vdv = new String[5095];
    int[] vdm = new int[5095];
    int[] vdd = new int[5095];

    public void ReadData() {
        try {
            Scanner sc = new Scanner(new File("vardi.txt"));
            for (int i = 0; i < 5095; i++) {
                String line = sc.nextLine();
                String[] data = line.split(";");
                vdv[i] = data[0];
                vdd[i] = Integer.parseInt(data[1]);
                vdm[i] = Integer.parseInt(data[2]);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Fails netika atrasts!");
        }
    }
    
    
    public String MekletVardu(String vards) {
        for (int i = 0; i < vdv.length; i++) {
            if (vdv[i].equals(vards)) return vards + " svin vārda dienu " + vdd[i] + "." + vdm[i] + ".";
        }
        return "Nav zināms!";
    }

    public String MekletDatumu(int diena, int menesis) {
        if (menesis > 12 || menesis < 1) return "Nederīgs datums";

        if (diena > 31)return "Nederīgs datums";
        else if (menesis == 4 || menesis == 6 || menesis == 9 || menesis == 11) {
            if (diena > 30) return "Nederīgs datums";
        } else if (menesis == 2) {
            if (diena > 29) return "Nederīgs datums";
        }
        
        String atbilde = "";
        boolean found = false;
        int s = 0, b = vdm.length - 1, v;
        do {
            v = (s + b) / 2;
            if (vdm[v] == menesis) {
                found = true;
            } else if (vdm[v] > menesis) {
                b = v - 1;
            } else {
                s = v + 1;
            }
        } while (s < b && !found);

        if (vdd[v] == diena) {
            int i = v;
            while (i < 5095 && vdd[i] == diena) {
                atbilde = atbilde + vdv[i] + " ";
                i++;
            }

            int j = v - 1;
            while (j > 0 && vdd[j] == diena) {
                atbilde = atbilde + vdv[j] + " ";
                j--;
            }
        } else if (vdd[v] < diena) {
            boolean f = false;
            int i = v;
            while (i < 5095 && !f) {
                i++;
                if (vdd[i] == diena) {
                    f = true;
                }
            }

            while (i < 5095 && vdd[i] == diena) {
                atbilde = atbilde + vdv[i] + " ";
                i++;
            }
        } else {
            boolean f = false;
            int i = v;
            while (i > 0 && !f) {
                i--;
                if (vdd[i] == diena) {
                    f = true;
                }
            }

            while (i > 0 && vdd[i] == diena) {
                atbilde = atbilde + vdv[i] + " ";
                i--;
            }
        }
        
        return atbilde;
    }
    
    public static void main(String[] args){
        
    }
}
