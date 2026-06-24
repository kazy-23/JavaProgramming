package Steks;

public class Steks {
    
    private String[] steks;
    private int top;
    private int n;
    
    public Steks(int n){
        this.n = n;
        steks = new String[n];
        top = -1;
    }
    
    public boolean irTuksa(){
        return top == -1;
    }
    
    public void pievienot(String s){
        if(top >= n-1) return;
        top++;
        steks[top] = s;
    }
    
    public void nonemt(){
        if(irTuksa()) return;
        steks[top] = null;
        top--;
    }
    
    public String pirmais(){
        if(irTuksa()) return "";
        return steks[top];
    }
    
    public static void main(String[] args) {
        Steks rm = new Steks(3);
        System.out.println(rm.pirmais());
        rm.nonemt();//testē tukšu rindu
        rm.pievienot("Saule");  //testē pievienošanu
        rm.pievienot("Merkurs");//testē pievienošanu
        rm.pievienot("Neptūns");//testē pievienošanu
        rm.pievienot("Zeme"); //testē pilnu rindu
        System.out.println(rm.pirmais());
        rm.nonemt();  //testē noņemsānu
        rm.pievienot("Mēness");  //testē pievienošanu masīva sākumā
        System.out.println(rm.pirmais());
        rm.nonemt();  //testē noņemšanu
        System.out.println(rm.pirmais());
        rm.nonemt();//testē noņemšanu
        System.out.println(rm.pirmais());
        rm.nonemt(); //testē noņemšanu
        System.out.println(rm.pirmais());
        rm.nonemt(); //testē noņemšanu no tukšas rindas
        rm.pievienot("Saturns");  //testē vai pareizi rinda atkal no jauna pildā 
        System.out.println(rm.pirmais());
        rm.nonemt();
    }
    
}