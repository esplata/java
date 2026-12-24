class Classe {
  double[] array;
  int numero;

  Classe(int numero) {
    this.numero = numero;
    array = new double[100];
  }

  protected void finalize() {
    System.out.println("Terminato " + numero);
  }
}

class Principale {
  public static void main(String args[]) {
    int i;
    for (i = 0; i < 100000; i++) {
      istanziatore(i);
      System.out.println("Istanza: " + i);
    }
    System.out.println("Fine programma: " + i);
  }

  public static void istanziatore(int numero) {
    Classe c = new Classe(numero);
  }
}
