
public class Triangolo extends Poligono {
  public Triangolo(double[] vertici) {
    super(vertici, "Triangolo");
  }

  public double area() {
    double dx, dy;
    double semip = lunghezza() / 2;
    dx = getPrincipali()[0] - getPrincipali()[2];
    dy = getPrincipali()[1] - getPrincipali()[3];
    double lato1 = Math.sqrt(dx * dx + dy * dy);
    dx = getPrincipali()[2] - getPrincipali()[4];
    dy = getPrincipali()[3] - getPrincipali()[5];
    double lato2 = Math.sqrt(dx * dx + dy * dy);
    dx = getPrincipali()[4] - getPrincipali()[0];
    dy = getPrincipali()[5] - getPrincipali()[1];
    double lato3 = Math.sqrt(dx * dx + dy * dy);
    return Math.sqrt(semip * (semip - lato1) * (semip - lato2) * (semip - lato3));
  }

  double base() {
    double dx, dy;
    dx = getPrincipali()[0] - getPrincipali()[2];
    dy = getPrincipali()[1] - getPrincipali()[3];
    return Math.sqrt(dx * dx + dy * dy);
  }

  double altezza() {
    return area() / base() * 2;
  }
}
