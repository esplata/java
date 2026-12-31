import java.awt.*;
import java.awt.event.*;

public class Controlli extends Frame {
  Color coloreCorrente = Color.BLACK;
  Color coloreAlternativo;
  GestoreEventi gestore;

  public Controlli() {
    initComponents();
    /* registra il gestore degli eventi presso
     * le sorgenti */
    gestore = new GestoreEventi();
    Rosso.addItemListener(gestore);
    Giallo.addItemListener(gestore);
    Verde.addItemListener(gestore);
    Ciano.addItemListener(gestore);

    ImpostaColore.addActionListener(gestore);
    Esci.addActionListener(gestore);
    /* assegna ad ogni componente le dimensioni
     * più opportune */
    pack();
  }

  public void paint(Graphics g) {
    g.setColor(coloreCorrente);
    g.fillArc(100, 100, 100, 100, 0, 100);
  }

  private void initComponents() {
    menuBar1 = new java.awt.MenuBar();
    file = new java.awt.Menu();
    ColoriAlternativi = new java.awt.Menu();
    Rosso = new java.awt.CheckboxMenuItem();
    Giallo = new java.awt.CheckboxMenuItem();
    Verde = new java.awt.CheckboxMenuItem();
    Ciano = new java.awt.CheckboxMenuItem();
    ImpostaColore = new java.awt.MenuItem();
    Esci = new java.awt.MenuItem();
    setLayout(new java.awt.GridLayout());
    addWindowListener(
        new java.awt.event.WindowAdapter() {
          public void windowClosing(java.awt.event.WindowEvent evt) {
            exitForm(evt);
          }
        });
    file.setLabel("Menu");
    ColoriAlternativi.setLabel("Menu");
    Rosso.setLabel("Rosso");
    ColoriAlternativi.add(Rosso);
    Giallo.setLabel("Giallo");
    ColoriAlternativi.add(Giallo);
    Verde.setLabel("Verde");
    ColoriAlternativi.add(Verde);
    Ciano.setLabel("Ciano");
    ColoriAlternativi.add(Ciano);
    file.add(ColoriAlternativi);
    ImpostaColore.setLabel("Colore Alternativo");
    file.add(ImpostaColore);
    file.addSeparator();
    Esci.setLabel("Esci");
    file.add(Esci);
    menuBar1.add(file);
    setMenuBar(menuBar1);
    pack();
  }

  private void exitForm(java.awt.event.WindowEvent evt) {
    /* termina il runtime corrente. Un valore diverso
     * da zero del parametro indicherebbe una conclusione
     * non regolare dell'applicazione */
    System.exit(0);
  }

  public static void main(String args[]) {
    Controlli finestra;
    // Istanzia la nuova finestra
    finestra = new Controlli();
    // Mostra la finestra
    finestra.setVisible(true);
    /* sposta sul desktop alle coordinate 200, 200
     * e ridimensiona a 300, 300 */
    finestra.setBounds(200, 200, 300, 300);
  }

  // classe interna per la gestione degli eventi
  public class GestoreEventi implements ActionListener, ItemListener {

    public void actionPerformed(ActionEvent e) {
      String etichetta = e.getActionCommand();
      if (etichetta.equals("Esci")) System.exit(0);
      else if (etichetta.equals("Colore predefinito")) {
        coloreCorrente = Color.BLACK;
        ImpostaColore.setLabel("Colore alternativo");
      } else if (etichetta.equals("Colore alternativo") & coloreAlternativo != null) {
        coloreCorrente = new Color(coloreAlternativo.getRGB());
        ImpostaColore.setLabel("Colore predefinito");
      }
      repaint();
    }

    public void itemStateChanged(ItemEvent e) {
      // CheckBoxMenuItem v = (CheckBoxMenuItem)e.getItrm();
      String etichetta = e.getItem().toString();
      // String etichetta = v.getLabel();
      if (etichetta.equals("Rosso")) {
        Giallo.setState(false);
        Verde.setState(false);
        Ciano.setState(false);
        if (Rosso.getState()) coloreAlternativo = Color.RED;
        else coloreAlternativo = null;
      } else if (etichetta.equals("Giallo")) {
        Rosso.setState(false);
        Verde.setState(false);
        Ciano.setState(false);
        if (Giallo.getState()) coloreAlternativo = Color.YELLOW;
        else coloreAlternativo = null;
      } else if (etichetta.equals("Verde")) {
        Rosso.setState(false);
        Giallo.setState(false);
        Ciano.setState(false);
        if (Verde.getState()) coloreAlternativo = Color.GREEN;
        else coloreAlternativo = null;
      } else if (etichetta.equals("Ciano")) {
        Rosso.setState(false);
        Verde.setState(false);
        Giallo.setState(false);
        if (Ciano.getState()) coloreAlternativo = Color.CYAN;
        else coloreAlternativo = null;
      }
    }
  }

  private java.awt.CheckboxMenuItem Ciano;
  private java.awt.Menu ColoriAlternativi;
  private java.awt.MenuItem Esci;
  private java.awt.CheckboxMenuItem Giallo;
  private java.awt.MenuItem ImpostaColore;
  private java.awt.CheckboxMenuItem Rosso;
  private java.awt.CheckboxMenuItem Verde;
  private java.awt.Menu file;
  private java.awt.MenuBar menuBar1;
}
