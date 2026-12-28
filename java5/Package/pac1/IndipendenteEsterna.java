package pac1;

public class IndipendenteEsterna {
  public void StampaMembriOggetto() {
    pac2.Principale princ = new pac2.Principale();
    System.out.println("StampaMembriOggetto di IndipendenteEsterna");

    System.out.println("classe Principale");
    /*  all'esterno di pac2 noAccass, che non è public,
     *  non è visibile neanche all'oggetto della
     *  classe Principale. */
    // System.out.println("princ.noAccess " + princ.noAccess);
    System.out.println("princ.pub " + princ.pub);
    /* la proprietà pri è visibile solo all'interno
     * della classe Principale e quindi la riga che segue
     * non è ammissibile */
    // System.out.println("princ.pri " + princ.pri)
    /* al di fuori del package neanche una variabile
     * di tipo Principale puó accedere ai membri protected
     * di Principale */
    // System.out.println("princ.pro " + princ.pro);
    System.out.println("");
    pac2.DerivataNelPackage deriv = new pac2.DerivataNelPackage();
    /* all'esterno di pac2 noAccess, che non è public,
     * non è visibile neanche all'ggetto della stessa
     * classe Principale */
    // System.out.println("deriv.noAccess " + deriv.noAccess);
    System.out.println("deriv.pub " + deriv.pub);
    /* la proprietà pri è visibile solo all'interno
     * della classe Principale e quindi la riga che segue
     * non è ammissibile */
    // System.out.println("deriv.pri " + deriv.pri);
    /* all'esterno di pac2 pro, protected, non è
     * visibile se non alle sottoclassi di
     * DerivataNelPackage o di Principale */
    // System.out.println("deriv.pro " + deriv.pro);
  }
}
