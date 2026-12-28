public class UsoInterfacce {
  Triangolo tri;
  Circonferenza cir;

  public static void main(String[] args) {
    Triangolo tri;
    Circonferenza cir;
    double[] datiTri = {0, 0, 0, 3, 4, 0};
    double[] datiCir = {0, 0, 4};
    tri = new Triangolo(datiTri);
    descrivi(tri);
    cir = new Circonferenza(datiCir);
    descrivi(cir);
  }

  static void descrivi(FiguraGeometrica fig) {
    System.out.println("Figura: " + fig.Figura());
    System.out.println(" Lunghezza: " + fig.lunghezza());
  }
}
