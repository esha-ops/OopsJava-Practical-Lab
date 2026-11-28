/* Question 12
Write  a Java Swing application called Color Selector that lets the user choose colors using three checkboxes: Red, Green, and Blue. Include a JLabel titled “Selected Color” and a JButton labeled “Apply Color”.
When the button is clicked, the label’s background should change based on the selected color combination:
•	Red → RED
•	Green → GREEN
•	Blue → BLUE
•	Red + Green → YELLOW
•	Red + Blue → MAGENTA
•	Green + Blue → CYAN
•	Red + Green + Blue → WHITE
If no color is selected, show “No color selected”.
Use event handling to check the checkbox states and update the label.
The label must be opaque and have a visible border.
*/


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorSelector extends JFrame implements ActionListener {

    JCheckBox red, green, blue;
    JLabel label;
    JButton apply;

    ColorSelector() {

        setTitle("Color Selector");
        setSize(350, 300);
        setLayout(new FlowLayout());

        red = new JCheckBox("Red");
        green = new JCheckBox("Green");
        blue = new JCheckBox("Blue");

        label = new JLabel("Selected Color", JLabel.CENTER);
        label.setPreferredSize(new Dimension(250, 60));
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        apply = new JButton("Apply Color");
        apply.addActionListener(this);

        add(red);
        add(green);
        add(blue);
        add(label);
        add(apply);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        boolean r = red.isSelected();
        boolean g = green.isSelected();
        boolean b = blue.isSelected();

        if (!r && !g && !b) {
            label.setText("No color selected");
            label.setBackground(Color.WHITE);
        }
        else if (r && g && b) {
            label.setText("White");
            label.setBackground(Color.WHITE);
        }
        else if (r && g) {
            label.setText("Yellow");
            label.setBackground(Color.YELLOW);
        }
        else if (r && b) {
            label.setText("Magenta");
            label.setBackground(Color.MAGENTA);
        }
        else if (g && b) {
            label.setText("Cyan");
            label.setBackground(Color.CYAN);
        }
        else if (r) {
            label.setText("Red");
            label.setBackground(Color.RED);
        }
        else if (g) {
            label.setText("Green");
            label.setBackground(Color.GREEN);
        }
        else {
            label.setText("Blue");
            label.setBackground(Color.BLUE);
        }
    }

    public static void main(String[] args) {
        new ColorSelector();
    }
}
