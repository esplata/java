package pac2;

public class IndipendenteNelPackage {
  public void StampaMembriOggetto() {
    Principale princ = new Principale();
    System.out.println("StampaMembriOggetto di DerivataNelPackage");
    System.out.println("classe Principale");
    System.out.println("princ.noAccess " + princ.noAccess);
    System.out.println("princ.pub " + princ.pub);
    /* la proprietà pri è visibile solo all'interno
     * della classe Principale e quindi la riga che segue
     * non è ammissibile */
    // System.out.println ("princ.pri " + princ.pri);
    System.out.println("princ.pro " + princ.pro);
    System.out.println("");
    DerivataNelPackage deriv = new DerivataNelPackage();
    System.out.println("classe Derivata");
    System.out.println("deriv.noAccess " + deriv.noAccess);
    System.out.println("deriv.pub " + deriv.pub);
    /* la proprietà pri è visibile solo all'interno
     * della classe Principale e quindi la riga che segue
     * non è ammissibile */
    // System.out.println("derv.pri " + deriv.pri);
    System.out.println("deriv.pro " + deriv.pro);
  }
}
