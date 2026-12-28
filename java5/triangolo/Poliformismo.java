/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cesaref
 */
public class Poliformismo {
    // crea una nuova istanza di Poliformismo
    public Poliformismo(){
        
    }
    public static void main(String [] args){
        Triangolo t;
        Triangolo3D t3 = new Triangolo3D(0, 0, 0, 3, 4, 0, 0, 0, 12);
        /* il perimetro viene calcolato dal codice
        della sottoclasse */
        System.out.println("Il perimetro del triangolo 3D è " + t3.perimetro());
        /* si assegna a una variabile di tipo 
        della superclasse un riferimento all'oggetto */ 
        //t = t3;
        t = new Triangolo(0,0,3,4,0,0);
        /* si calcola il perimetro tramite una variabile
        di tipo della superclasse */ 
        System.out.println("Il perimetro del triangolo è " + t.perimetro());
    }
    
}
