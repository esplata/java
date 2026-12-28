class Calcolatrice {
  public double calcola(String algebrica) throws NumberFormatException {
    /* Se non contiene ( o è già un'espressione semplice o è errata.
     * L'ultima chiamata ricorsiva termina qui. )*/
    if (algebrica.indexOf("(") < 0) return espressioneSemplice(algebrica);
    String espSemplice, nuova;
    double valEspSemplice;
    int posAperta = -1, posAperta2 = 0, posChiusa = 0;
    /* Ripete il ciclo purch`ci sia unab( successiva a quella corrente
     * o finchè non trova una successione () */
    do {
      posAperta = algebrica.indexOf("(", posAperta + 1);
      posAperta2 = algebrica.indexOf("(", posAperta + 1);
      posChiusa = algebrica.indexOf(")", posAperta + 1);
    } while ((posAperta2 != -1) && (posAperta2 <= posChiusa));
    // estrae l'espressione semplice racchiusa da ( e )
    espSemplice = algebrica.substring(posAperta + 1, posChiusa);
    // Calcola il valore de''espressione semplice
    valEspSemplice = espressioneSemplice(espSemplice);
    /* sostituisce il valore all'espressione semplice
     * e toglie le parenteri che la racchiudono */
    nuova = algebrica.substring(0, posAperta) + valEspSemplice + algebrica.substring(posChiusa + 1);
    // chiama ricorsivamente se stesso
    return calcola(nuova);
  }

  public double espressioneSemplice(String esprss) throws NumberFormatException {
    /* Si contano gli operatori per dimensionare
     * correttamente il vettore oper
     * numOperatori contiene il numero di operatori parenterinell'espressione semplice */
    int numOperatori = 0;
    char car, car2;
    /* kl ciclo scorre tutti i caratteri dell'espressione
     * semplice*/
    for (int i = 0; i < esprss.length(); i++) {
      /* car contiere il carattere corrente,
       * ottenuto mediante il metodo charAt(int indice)
       * della classe String */
      car = esprss.charAt(i);
      /* se il carattere corrente è un operatori
       * numOperatori viene incrementato, tranne il caso di
       * + e - , in cui si deve verificare che non siano
       * preceduti da un altro operatore. In questa
       * situazione non si fa nulla, perchè rappresentano il
       * segno dell'operando che precedono */
      switch (car) {
        case '^':
          numOperatori++;
          break;
        case '*':
          numOperatori++;
          break;
        case '/':
          numOperatori++;
          break;
        case '+':
          if (i == 0) break;
          /* car2 è il carattere precedente al + in
           * esame: se è un operatore, allora non lo è
           * il segno + */
          car2 = esprss.charAt(i - 1);
          if ((car2 == '^') | (car2 == '*') | (car2 == '/') | (car2 == '+') | (car2 == '-')) break;
          numOperatori++;
          break;
        case '-':
          if (i == 0) break;
          /* car2 è il carattere precedente al - in
           * esame: se è un operatore, allora non lo è
           * il segno - */
          car2 = esprss.charAt(i - 1);
          if ((car2 == '^') | (car2 == '*') | (car2 == '/') | (car2 == '+') | (car2 == '-')) break;
          numOperatori++;
          break;
      }
    }
    // se non vi sono operatori l'espressione è già un numero
    if (numOperatori == 0) return Double.parseDouble(esprss);
    // Costruzione dell'array di stringhe
    int pos1, pos2, indiceCorrente;
    // array ordinato che si costruisce
    String oper[] = new String[numOperatori * 2 + 1];
    /* Sia la posizione dell'operatore corrente sia quella
     * del precedente vengono inizializzate in modo che
     * indichino una posizione subito precedente l'inizio
     * della stringa */
    pos1 = pos2 = -1;
    // nell'array la prima posizione è libera
    indiceCorrente = 0;
    /* Si effettua un ciclo su tutti i caratteri
     * dell'espressione semplice */
    for (int i = 0; i < esprss.length(); i++) {
      car = esprss.charAt(i);
      /* si verifica che il carattere corrente sia
       * un operatore. In caso contrario non si fa nulla */
      switch (car) {
        case '^':
          /* pos1 contiene la posizione dell'operatore
           * precedente, che viene assegnata a pos2 */
          pos2 = pos1;
          /* si aggiorna pos1 in modo che rifletta la
           * posizione dell'operatore corrente */
          pos1 = i;
          /* si assegna alla prima posizione libera
           * nell'array un riferimento a una stringa
           * contenente tutti i caratteri dell'espressione
           * semplice a partire da quello successivo
           * all'operatore precedente sino al carattere
           * corrente escluso */
          oper[indiceCorrente] = esprss.substring(pos2 + 1, i);
          /* si aggiorna la posizione disponibile
           * nell'array */
          indiceCorrente++;
          // Si pone nell'array l'operatore
          oper[indiceCorrente] = "^";
          indiceCorrente++;
          break;
        case '*':
          pos2 = pos1;
          pos1 = i;
          oper[indiceCorrente] = esprss.substring(pos2 + 1, i);
          indiceCorrente++;
          oper[indiceCorrente] = "*";
          indiceCorrente++;
          break;
        case '/':
          pos2 = pos1;
          pos1 = i;
          oper[indiceCorrente] = esprss.substring(pos2 + 1, i);
          indiceCorrente++;
          oper[indiceCorrente] = "/";
          indiceCorrente++;
          break;
        case '+':
          /* se il carattere corrente è il primo,
           * allora il carattere + è il segno del primo
           * operando */
          if (i == 0) break;
          /* se il carattere precedente è un operatore,
           * allora è il segno dell'operando che segue
           * e quindi non si fa nulla.*/
          car2 = esprss.charAt(i - 1);
          if ((car2 == '^') | (car2 == '*') | (car2 == '/') | (car2 == '+') | (car2 == '-')) break;
          /* verificato che non si tratta del segno
           * dell'operando che segue, si procede come
           * al solito. */
          pos2 = pos1;
          pos1 = i;
          oper[indiceCorrente] = esprss.substring(pos2 + 1, i);
          indiceCorrente++;
          oper[indiceCorrente] = "+";
          indiceCorrente++;
          break;
        case '-':
          if (i == 0) break;
          car2 = esprss.charAt(i - 1);
          if ((car2 == '^') | (car2 == '*') | (car2 == '/') | (car2 == '+') | (car2 == '-')) break;
          pos2 = pos1;
          pos1 = i;
          oper[indiceCorrente] = esprss.substring(pos2 + 1, i);
          indiceCorrente++;
          oper[indiceCorrente] = "-";
          indiceCorrente++;
          break;
      }
    }
    /* l'ultimo operando dell'espressione semplice è rimasto
     * escluso, poichè con ogni operatore è stato aggiunto
     * l'operando precedente. Lo si aggiunge all'array */
    oper[indiceCorrente] = esprss.substring(pos1 + 1, esprss.length());
    /* la ricerca di '^' inizia dal secondo elemento
     * del vettore.*/
    indiceCorrente = 1;
    /* si prosegue la ricerca finchè la posizione corrente
     * è interna al vettore o finchè non si incontra
     * una stringa vuota. */
    while ((indiceCorrente < oper.length) && (!oper[indiceCorrente].equals(""))) {
      if (oper[indiceCorrente].equals("^")) {
        /* se si è trovato "^" si effettua il calcolo e
         * lo si mette nella posizione precedente a quella
         * dell'operatore */
        oper[indiceCorrente - 1] =
            ""
                + Math.pow(
                    Double.parseDouble(oper[indiceCorrente - 1]),
                    Double.parseDouble(oper[indiceCorrente + 1]));
        // si spostano tutte le stringhe nel vettore
        for (int j = indiceCorrente + 2; j < oper.length; j++) oper[j - 2] = new String(oper[j]);
        /* le ultime due posizioni del vettore vengono
         * riferite a due stringhe vuote */
        oper[oper.length - 1] = "";
        oper[oper.length - 2] = "";
      } else {
        /* se non si è trovato ^, lo si cerca
         * nella posizione di indice dispari successiva */
        indiceCorrente += 2;
      }
    }
    // inizia la ricerca di * e /
    indiceCorrente = 1;
    while ((indiceCorrente < oper.length) && (!oper[indiceCorrente].equals(""))) {
      // si cerca indifferentemente * o /
      switch (oper[indiceCorrente].charAt(0)) {
        case '*':
          oper[indiceCorrente - 1] =
              ""
                  + Double.parseDouble(oper[indiceCorrente - 1])
                      * Double.parseDouble(oper[indiceCorrente + 1]);
          for (int j = indiceCorrente + 2; j < oper.length; j++) oper[j - 2] = new String(oper[j]);
          oper[oper.length - 1] = "";
          oper[oper.length - 2] = "";
          break;
        case '/':
          oper[indiceCorrente - 1] =
              ""
                  + Double.parseDouble(oper[indiceCorrente - 1])
                      / Double.parseDouble(oper[indiceCorrente + 1]);
          for (int j = indiceCorrente + 2; j < oper.length; j++) oper[j - 2] = new String(oper[j]);
          oper[oper.length - 1] = "";
          oper[oper.length - 2] = "";
          break;
        default:
          indiceCorrente += 2;
      }
    }
    // inizia la ricerca di + e -
    indiceCorrente = 1;
    while ((indiceCorrente < oper.length) && (!oper[indiceCorrente].equals(""))) {
      switch (oper[indiceCorrente].charAt(0)) {
        case '+':
          oper[indiceCorrente - 1] =
              ""
                  + (Double.parseDouble(oper[indiceCorrente - 1])
                      + Double.parseDouble(oper[indiceCorrente + 1]));
          for (int j = indiceCorrente + 2; j < oper.length; j++) oper[j - 2] = new String(oper[j]);
          oper[oper.length - 1] = "";
          oper[oper.length - 2] = "";
          indiceCorrente = 1;
          break;
        case '-':
          oper[indiceCorrente - 1] =
              ""
                  + (Double.parseDouble(oper[indiceCorrente - 1])
                      - Double.parseDouble(oper[indiceCorrente + 1]));
          for (int j = indiceCorrente + 2; j < oper.length; j++) oper[j - 2] = new String(oper[j]);
          oper[oper.length - 1] = "";
          oper[oper.length - 2] = "";
          break;
        default:
          indiceCorrente += 2;
      }
    }
    // restituisce il valore trovato al metodo chiamante
    return (Double.parseDouble(oper[0]));
  }
}
/*
class Principale {
  public static void main(String args[]) throws NumberFormatException {
    String espressione = "";
    Calcolatrice calc = new Calcolatrice();
    double risultato;
    for (int i = 0; i < args.length; i++) espressione = espressione + args[i];
    System.out.println(espressione);
    risultato = calc.calcola(espressione);
    System.out.println("Il risultato è " + risultato);
  }
}
*/
