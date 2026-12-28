class Scatola {
  double altezza, profondita, larghezza;

  Scatola(double alt, double prof, double largh) {
    altezza = alt;
    profondita = prof;
    larghezza = largh;
  }

  public double volume() {
    return (altezza * profondita * larghezza);
  }
}
