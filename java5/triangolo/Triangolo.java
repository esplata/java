/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cesaref
 */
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

