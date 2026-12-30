import java.awt.*;
import java.awt.event.*;

public class principale extends Frame {
  static int mouseX;
  static int mouseY;
  static boolean mouseClick = false;

  public static void main(String argc[]) {
    final principale fin = new principale();
    fin.setTitle("Finestra di prova");
    fin.setSize(300, 400);

    fin.addWindowListener(
        new WindowAdapter() {
          public void windowClosing(WindowEvent e) {
            chiudiFinestra();
          }
        });
    fin.addMouseListener(
        new MouseAdapter() {
          public void mouseClicked(MouseEvent e) {
            mouseX = e.getX();
            mouseY = e.getY();
            mouseClick = true;
            fin.repaint();
          }
        });
    fin.setVisible(true);
  }

  public void paint(Graphics g) {
    if (mouseClick) {
      g.setColor(Color.RED);
      g.fillArc(mouseX, mouseY, 10, 10, 0, 360);
      g.setColor(Color.GREEN);
      g.fillRect(mouseX + 50, mouseY - 40, 10, 30);
      mouseClick = false;
    }
  }

  static void chiudiFinestra() {
    System.exit(0);
  }
}
