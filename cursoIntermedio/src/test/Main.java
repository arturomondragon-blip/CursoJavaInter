package test;

public class Main {
    public static void main(String[] args) {
        Felino miFelino = new Felino("león", 58);

        miFelino.tomarAgua(); 
        miFelino.dormir();      
        miFelino.cazar();       
        
        Perro miPerro = new Perro ("pastor alemán", 29);
        miPerro.tomarAgua(); 
        miPerro.dormir();      
        miPerro.hacerLadrido();
        miPerro.correr();
       
    }
}
