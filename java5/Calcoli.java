class Calcoli {
  public static void main(String args[]) {
    // Dichiara 3 variabili
    int num1 = 10, num2 = 100, somma;
    // inizializza la variabile somma
    somma = num1 + num2;
    // mostra i valuri delle variabili
    System.out.print("num1 vale: " + num1 + ", ");
    System.out.print("num2 vale: " + num2 + ", ");
    System.out.println("somma vale: " + somma);
    // Assegna a num1 il valore 20
    num1 = 20;
    System.out.println("num1 vale ora 20 ma somma vale " + somma);
    // Assegnas a num2 il doppio del suo valore
    num2 = num2 * 2;
    // Assegna a somma il valore aggiornato
    somma = num1 + num2;
    System.out.println("");
    System.out.print("num1 vale " + num1 + ", ");
    System.out.print("num2 vale " + num2 + ", ");
    System.out.println("somma vale " + somma);
  }
}
