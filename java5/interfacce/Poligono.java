public abstract class Poligono implements FiguraChiusa {
  /* coordinate dei vertici in ordine orario o
   * antiorario. Ogni vertice è descritto dalla sua
   * coordinata X e dalla sua coordinata Y. Se i vertici
   * sono N, allora l'array ha 2N componenti.  */
  private double[] puntiOrdinati;
  private String nomeFigura;

  public Poligono(double[] vertici, String nome) {
    this.puntiOrdinati = vertici;
    this.nomeFigura = nome;
  }

  public double[] getPrincipali() {
    // restituisce l'array puntiOrdinati
    return puntiOrdinati;
  }

  public final double lunghezza() {
    double valore = 0, dx, dy;
    for (int i = 0; i < puntiOrdinati.length - 2; i += 2) {
      dx = puntiOrdinati[i] - puntiOrdinati[i + 2];
      dy = puntiOrdinati[i + 1] - puntiOrdinati[i + 3];
      valore += Math.sqrt(dx * dx + dy * dy);
    }
    /* aggiunge la distanza tra l'ultimo punto
     * ed il primo */
    dx = puntiOrdinati[puntiOrdinati.length - 2] - puntiOrdinati[0];
    dy = puntiOrdinati[puntiOrdinati.length - 1] - puntiOrdinati[1];
    valore += Math.sqrt(dx * dx + dy * dy);
    return valore;
  }

  public final void trasla(double dx, double dy) {
    for (int i = 0; i < puntiOrdinati.length; i += 2) {
      puntiOrdinati[i] += dx;
      puntiOrdinati[i + 1] += dy;
    }
  }

  public final String Figura() {
    return nomeFigura;
  }
}
