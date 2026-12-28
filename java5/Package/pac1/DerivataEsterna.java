package pac1;

public class DerivataEsterna extends pac2.Principale {
  public void StampaVarIstanza() {
    System.out.println("·StampaVaiIstanza di DerivataEsterna");
    /* noAccass è accessibile solamente all'interno di
     * pac1 e quindi la riga che segue non è accettabile. */
    // System.out.println("noAccess " + noAccess);
    System.out.println("pub " + pub);
    /* la riga che segue è commentata, poichè pri è
     * valida solamente nella classe Principale */
    // System.out.println("pri " + pri);
    System.out.println("pro " + pro);
  }

  public void StampaMembriOggetto() {
    pac2.Principale princ = new pac2.Principale();
    System.out.println("StampaMembriOggetto di DerivataEsterna");
    System.out.println("classe Principale");
    /* all'esterno di pac2 noAccess, che non è public,
     * non è visibile neanche agli oggetti della stessa
     * classe Principale */
    // System.out.println("princ.noAccess " + princ.noAccess);
    System.out.println("princ.pub " + princ.pub);
    /* la proprietà pri è visibile solo all'interno
     * della classe Principale e quindi la riga che segue
     * non è ammissibile */
    // System.out.println("princ.pri " + princ.pri);
    // System.out.println("princ.pro " + princ.pro);
    pac2.DerivataNelPackage deriv = new pac2.DerivataNelPackage();
    System.out.println("");
    System.out.println("classe DerivataNelPackage");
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
