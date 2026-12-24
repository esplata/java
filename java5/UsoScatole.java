class UsoScatole {
  public static void main(String args[]) {
    Scatola scat;
    ScatolaPesante scatPes = new ScatolaPesante();
    System.out.println("Proprietà della scatola: ");
    /* utilizzo di variabili di istanza ereditate
     * dalla classe Scatola */
    scatPes.altezza = 3;
    scatPes.larghezza = 4;
    scatPes.profondita = 5;
    // utilizzo della variabili di istanza proprie
    scatPes.peso = 30;
    /* utilizzo del metodo ereditario
     * dalla classe Scatola */
    System.out.println("volume: " + scatPes.volume());
    // utilizzo dei propri metodi
    System.out.println("superficie: " + scatPes.superficie());
    System.out.println("peso specifico: " + scatPes.pesoSpecifico());
    // Assegnazione del riferimento alla variabile scat
    scat = scatPes;
    System.out.println("Accesso tramite variabile di tipo Scatola");
    // utilizzo dei metodi della classe scatola
    System.out.println("volume: " + scat.volume());
    // la riga seguente è commentata perchè errata
    /* System.out.println("peso specifico: " + scat.pesoSpecifico()); */
  }
}
