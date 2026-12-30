class Principale {
  public static void main(String args[]) throws NumberFormatException {
    String espressione = "";
    // CalcolatriceEstesa calc = new CalcolatriceEstesa();
    CalcolatriceScientifica calc = new CalcolatriceScientifica();
    double risultato;
    for (int i = 0; i < args.length; i++) espressione = espressione + args[i];
    /* espressione = "3 - 2 * (8+2^2)sto";
    risultato = calc.calcola(espressione);
    System.out.print("L'espressione " + espressione + " vale ");
    System.out.println(risultato);
    System.out.println("La memoria vale " + calc.memoria());
    espressione = "15-mem/2me+"; */
    espressione = "4 + 5 * ( sin( 4.0 ) + log( 9 ) )";

    risultato = calc.calcola(espressione);
    System.out.print("L'espressione " + espressione + " vale ");
    System.out.println(risultato);
    System.out.println("La memoria vale " + calc.memoria());
  }
}
