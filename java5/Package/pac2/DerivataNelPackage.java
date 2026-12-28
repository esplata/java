package pac2;

public class DerivataNelPackage extends Principale {
  public void StampaVarIstanza() {
    System.out.println("StampaVarIstanza di DerivataNelPackage");
    System.out.println("noAccess " + noAccess);
    System.out.println("pub " + pub);
    /* la riga che segue è commentata, poichè pri è
     * valida solamente nella classe Principale */
    // System.out.println("pri " + pri);
    System.out.println("pro " + pro);
  }

  public void StampaMembriOggetto() {
    Principale princ = new Principale();
    System.out.println("");
    System.out.println("StampaMembriOggetto di DerivataNelPackage");
    System.out.println("princ.noAccess " + princ.noAccess);
    System.out.println("princ.pub " + princ.pub);
    /* la proprieta pri è visibile solo all'interno
     * della classe Principale e quindi la riga che segue
     * non è ammissibile */
    // System.out.println("princ.pri " + princ.pri);
    System.out.println("princ.pro " + princ.pro);
  }
}
