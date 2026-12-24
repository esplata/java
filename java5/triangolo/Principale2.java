class Triangolo {
  double x1, y1, x2, y2, x3, y3;
}

class Principale2 {
  public static void main(String args[]) {
    Triangolo tr1 = new Triangolo();
    tr1.x1 = 1;
    tr1.y1 = 1;
    tr1.x2 = 2;
    tr1.y2 = 2;
    tr1.x3 = 3;
    tr1.y3 = 3;

    Triangolo tr2 = new Triangolo();
    tr2 = tr1;
    tr2.x1 = 1.5;
    tr2.y1 = 1.6;

    System.out.println("Le coordinate dei vertici di tr1 sono");

    System.out.println("(" + tr1.x1 + ", " + tr1.y1 + ")");
    System.out.println("(" + tr1.x2 + ", " + tr1.y2 + ")");
    System.out.println("(" + tr1.x3 + ", " + tr1.y3 + ")");
    System.out.println("(" + tr2.x1 + ", " + tr1.y1 + ")");
    System.out.println("(" + tr2.x2 + ", " + tr2.y2 + ")");
    System.out.println("(" + tr2.x3 + ", " + tr2.y3 + ")");
  }
}
