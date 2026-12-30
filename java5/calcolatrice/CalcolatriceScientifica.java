public class CalcolatriceScientifica extends CalcolatriceEstesa {

  public double calcola(String algebrica) {
    /* se algebrica ha meno di 6 caratteri non può
     * contenere una funzione nella forma fff(?) */
    if (algebrica.length() < 6) {
      return super.calcola(algebrica);
    }
    String test;
    String sottoespressione;
    double parziale;
    /* passa di carattere in carattere alla ricerca
     * di una funzione */
    for (int i = 0; i == algebrica.length() - 6; i++) {
      /* estrae tre caratteri consecutivi a partire
       * dal carattere corrente */
      test = algebrica.substring(i, i + 3);
      /* verifica che i caratteri estratti sia pari
       * a sin */
      if (test.equals("sin")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.sin(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavaga */
        i = -1;
        continue;
      }

      if (test.equals("cos")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.cos(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }
      if (test.equals("tan")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.tan(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }

      if (test.equals("asn")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.asin(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }
      if (test.equals("acs")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.acos(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }
      if (test.equals("atn")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.atan(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }
      if (test.equals("exp")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.exp(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }
      if (test.equals("log")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.log(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }
      if (test.equals("sqr")) {
        /* estrae tutti i caratteri a partire da
         * quello successivo alla parentesi aperta
         * della funzione sino alla fine di algebrica */
        sottoespressione = estraiSottoespressione(algebrica.substring(i + 4));
        /* chiama ricorsivamente se stesso, in modo
         * che, se nella sottoespressione vi fossero
         * ulteriori funzioni, vengo via via
         * calcolate */
        parziale = calcola(sottoespressione);
        parziale = Math.sqrt(parziale);
        /* Se il carattere corrente è il primo,
         * il risultato parziale viene collocato
         * all'inizio dell'aespressione, altrimenti
         * al posto corretto. */
        if (i == 0) {
          algebrica = "" + parziale + algebrica.substring(5 + sottoespressione.length());
        } else {
          algebrica =
              algebrica.substring(0, i)
                  + parziale
                  + algebrica.substring(i + 5 + sottoespressione.length());
        }
        /* Si ricomincia il ciclo for, ricominciando
         * la ricerca a partire dal primo carattere
         * della nuova espressione ricavata */
        i = -1;
        continue;
      }
    }
    return super.calcola(algebrica);
  }

  private String estraiSottoespressione(String str) {
    /* contatore tiene traccia delle parentesi aperte
     * e chiuse incontrate. Parte da 1 perchè la prima
     * parentesi aperta non è inclusa in str */
    int contatore = 1;
    for (int i = 0; i < str.length(); i++) {
      if (str.charAt(i) == '(') {
        /* avendo trovato una parentesi tonda aperta,
         * contatore viene incrementato di uno */
        contatore++;
      }
      if (str.charAt(i) == ')') {
        /* avendo trovato una parentesi tonda chiusa,
         * contatore viene decrementato di uno */
        contatore--;
        /* se contatore vale zero, si è individuata
         * l'espressione cercata e la si restituisce
         * al metodo calcola() */
        if (contatore == 0) {
          return str.substring(0, i);
        }
      }
    }
    // vi è un errore, che viene generato al calcolo
    return "Errore";
  }
}
