package searchandsort;
public class GatavojotiesKD {
    //klases skolēnu uzvārdi alfabēta secībā
    String[] klasesUzvardi={"Apse","Atvars","Celms","Grasis","Liepa","Magone","Pavlova"};
    //klases skolēnu vārdi uzvārdu secībā
    String[] klasesVardi={"Una","Ivo","Pēteris","Nils","Laila","Inta","Zoja"};
    //klases skolēnu skolēnu dzimšanas gadu uzvārdu secībā
    int[] dzGadi={2005, 2003,2004,2005,2004,2003,2005};
    
    //metode, kas atgriež klases jaunāko skolēnu vārdu un uzvārdu sarakstu
    public String jaunakie(){
        String rez="";
        int min=dzGadi[0];
        for(int i=1; i<dzGadi.length;i++){
            if(min>dzGadi[i])min=dzGadi[i];
        }
        for(int i=0;i<dzGadi.length;i++){
            if(dzGadi[i]==min){
                rez+=klasesVardi[i]+" "+klasesUzvardi[i]+"\n";
            }
        }
        return rez;
    }
    // metode, kas atgriež vietu, kur klases sarakstā vajadzētu ievietot jauno skolēnu
    public int atrastVietu(String jaunsUzv){
        int s=0,b=klasesUzvardi.length-1,v;
        if(klasesUzvardi[0].compareTo(jaunsUzv)>=0)return 0;
        if(klasesUzvardi[klasesUzvardi.length-1].compareTo(jaunsUzv)<=0)return klasesUzvardi.length;
        do{
            v=(s+b)/2;
            if(klasesUzvardi[v].equals(jaunsUzv))return v;
            if(klasesUzvardi[v].compareTo(jaunsUzv)<0)s=v+1;
            else b=v-1;
       }while(s<=b);
       return v;
    }
    // metode, kas atgriež datus par n-to skolēnu
    public String info(int n){
        if(n<0 || n>=klasesVardi.length)return "nav tāda skolēna";
        return klasesVardi[n]+" "+klasesUzvardi[n]+" "+dzGadi[n];
    }
    //metode, kas nomaina n-tā skolēna uzvārdu un ieliek to alfabētiski pareizā vieta
    public void uzvardaMaina(int n, String citsUzv){
        if(n>=0 && n<klasesUzvardi.length){
            int jaunaVieta=atrastVietu(citsUzv);
            if(n<jaunaVieta){
                int i=n;
                while(i<klasesUzvardi.length-1 && i<jaunaVieta-1){
                    klasesUzvardi[i]=klasesUzvardi[i+1];
                    i++;
                }
                klasesUzvardi[i]=citsUzv;
            }else{
                int i=n;
                while(i>0 && i>=jaunaVieta){
                    klasesUzvardi[i]=klasesUzvardi[i-1];
                    i--;
                }
                klasesUzvardi[jaunaVieta]=citsUzv;
            }
        }
    }
    //metode, kas izvada visua uzvārdus
    public void izvadaUzv(){
         for(int i=0;i<dzGadi.length;i++){
             System.out.print(klasesUzvardi[i]+"  ");
         }
         System.out.println("");
    }
    public static void main(String[] args) {
     GatavojotiesKD kd=new GatavojotiesKD();
        // testē jaunāko skolēnu atrašanu
        //System.out.println(kd.jaunakie());
        //test;e jaunā uzvārda vietas atrašanu
        System.out.println(kd.atrastVietu("Lapa"));// visi testi Ape, Zieds, Buls, Liepa
        kd.uzvardaMaina(6, "Ape"); //testē kā Pavlova maina uzvārdu
        kd.izvadaUzv();
        
    }
    
}
