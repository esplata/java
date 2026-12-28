public class Circonferenza implements FiguraChiusa {
  private double[] centroRaggio;
  private String nomeFigura;

  public Circonferenza(double[] valori) {
    this.centroRaggio = valori;
    this.nomeFigura = "Circonferenza";
  }

  public final String Figura() {
    return nomeFigura;
  }

  public final double[] getPrincipali() {
    return centroRaggio;
  }

  public double area() {
    return (Math.pow(lunghezza(), 2) * Math.PI);
  }

  public double lunghezza() {
    return 2 * Math.PI * centroRaggio[2];
  }

  public final void trasla(double dx, double dy) {
    centroRaggio[0] += dx;
    centroRaggio[1] += dy;
  }
}
