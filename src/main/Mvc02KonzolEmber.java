package main;

import modell.EmberModell;
import nezet.CuiNezet;
import nezet.JopNezet;
import vezerlo.CuiVezerlo;
import vezerlo.JopVezerlo;

public class Mvc02KonzolEmber {

    public static void main(String[] args) {
        CuiNezet nezet = new CuiNezet();
        //JopNezet nezet = new JopNezet();
        
        //EmberModell modell = new EmberModell(nezet.getNev(), nezet.getKor());
        EmberModell modell = new EmberModell();
        CuiVezerlo vezerlo = new CuiVezerlo(modell, nezet);
        //JopVezerlo vezerlo = new JopVezerlo(modell, nezet);
    }
    
}
