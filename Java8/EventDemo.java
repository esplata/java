// Handle an event in a Swing program.

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class EventDemo {
    JLabel jlab;
    EventDemo(){
        // Create a  new JFrame container
        JFrame jfrm = new JFrame("An event example");

        // Specify FlowLayout for the layout manager
        jfrm.setLayout(new FlowLayout());

        // Give the frame an initial size.
        jfrm.setSize(320, 150);

        //Terminate the program when the user closes the application.
        jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //make a textField
        JTextField jtxtf = new JTextField(30);
        // make two buttons.
        JButton jbtnAlpha = new JButton("Alpha");
        JButton jbtnBeta = new JButton("Beta");

        // Add action listener for Alpha
        jbtnAlpha.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae) {
                jlab.setText("Alpha was pressed");
            }
        });
        // Add action listener for Beta
        jbtnBeta.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae) {
                jlab.setText("Beta was pressed");
                // if (jtxtf.getText().length() > 1){
                //     jlab.setText(jtxtf.getText());
                // }
            }
        });

        // Add buttons to the content pane.
        jfrm.add(jtxtf);
        jtxtf.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae) {
                jlab.setText(jtxtf.getText());
                }
        });

            jfrm.add(jbtnAlpha);
        jfrm.add(jbtnBeta);

        // Create a text-baseb label
        jlab = new JLabel("Press a button");
        // Add the label to the current pane
        jfrm.add(jlab);

        // Display the frame .
        jfrm.setVisible(true);
    }
    public static void main(String args[]){
        // Create the frame on the event dispatching thred
        SwingUtilities.invokeLater(new Runnable (){
            public void run(){
                new EventDemo();
            }
        });
    }
}