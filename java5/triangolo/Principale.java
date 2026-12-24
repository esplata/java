class Triangolo {
  private double x1, y1, x2, y2, x3, y3;

  public Triangolo(double x1, double y1, double x2, double y2, double x3, double y3) {
    boolean b;
    // Se b è TRUE almeno 2 vertici sono coincidenti
    b = distanza(x1, y1, x2, y2) == 0;
    b = b || (distanza(x1, y1, x3, y3) == 0);
    b = b || (distanza(x2, y2, x3, y3) == 0);
    /* Se non ci sono vertici coincidenti innizializza le variabili di istanza */
    if (!b) {
      /* Per riferirsi alle variabili d'istanza si usa this */
      this.x1 = x1;
      this.y1 = y1;
      this.x2 = x2;
      this.y2 = y2;
      this.x3 = x3;
      this.y3 = y3;
    }
  }

  public void trasla(double dx, double dy) {
    x1 += dx;
    y1 += dy;
    x2 += dx;
    y2 += dy;
    x3 += dx;
    y3 += dy;
  }

  public double perimetro() {
    double dist = 0;
    dist += distanza(x1, y1, x2, y2);
    dist += distanza(x1, y1, x3, y3);
    dist += distanza(x2, y2, x3, y3);
    return (dist);
  }

  public double distanza(double x1, double y1, double x2, double y2) {
    double dx = x1 - x2, dy = y1 - y2;
    return Math.sqrt(dx * dx + dy * dy);
  }

  public double x1() {
    return x1;
  }

  public double y1() {
    return y1;
  }

  public double x2() {
    return x2;
  }

  public double y2() {
    return y2;
  }

  public double x3() {
    return x3;
  }

  public double y3() {
    return y3;
  }
}

class Principale {
  public static void main(String args[]) {
    Triangolo tr1 = new Triangolo(1, 1, 2, 2, 3, 3);
    System.out.println("Le coordinate dei vertici di tr1 " + "sono");

    System.out.println("(" + tr1.x1() + ", " + tr1.y1() + ")");
    System.out.println("(" + tr1.x2() + ", " + tr1.y2() + ")");
    System.out.println("(" + tr1.x3() + ", " + tr1.y3() + ")");
    System.out.println("Il perimetro vale " + tr1.perimetro());

    /* Crea un triangolo con due vertici coincidenti */
    Triangolo tr2 = new Triangolo(1, 2, 1, 2, 3, 3);
    /* Mostra le coordiante dei vertici, che sono state inizializzate tutte automaticamente a 0 */
    System.out.println("Le coordinate dei vertici sono: ");

    System.out.println("(" + tr2.x1() + ", " + tr2.y1() + ")");
    System.out.println("(" + tr2.x2() + ", " + tr2.y2() + ")");
    System.out.println("(" + tr2.x3() + ", " + tr2.y3() + ")");
    System.out.println("Il perimetro vale " + tr2.perimetro());
  }
}
