public class CalcolatriceEstesa extends Calcolatrice {
  private double memoria;

  /* Crea una nuova istanza di CalcolatriceEstesa */
  public CalcolatriceEstesa() {
    memoria = 0;
  }

  public double calcola(String algebrica) throws NumberFormatException {
    double valore;
    int posizione;
    boolean memorizza = false;
    boolean aggiungi = false;
    /* Ricerca delle occorrenze di "mem" e sostituzione
     * con il valore della variabile memoria */
    do {
      posizione = algebrica.indexOf("mem");
      if (posizione != -1) {
        if (posizione == 0) {
          algebrica = memoria + algebrica.substring(3);
        } else {
          algebrica =
              algebrica.substring(0, posizione) + memoria + algebrica.substring(posizione + 3);
        }
      }
    } while (posizione != -1);
    posizione = algebrica.indexOf("me+");
    if (posizione != -1) {
      memorizza = true;
      algebrica = algebrica.substring(0, posizione);
    }
    posizione = algebrica.indexOf("sto");
    if (posizione != -1) {
      memorizza = true;
      algebrica = algebrica.substring(0, posizione);
    }
    /* se si deve memorizzare e aggiungere,
     * l'espressione è errata e viene restituito
     * il valore 0 */
    if (memorizza & aggiungi) return 0;
    valore = super.calcola(algebrica);
    if (memorizza) memoria = valore;
    if (aggiungi) memoria += valore;
    return valore;
  }

  // restituisce il valore in memoria
  double memoria() {
    return memoria;
  }
}
