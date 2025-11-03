import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI implements ActionListener {

    private JFrame frame;
    private JPanel panel;
    private JTextField firstNumberField, secondNumberField, resultField;
    private JButton plusButton, minusButton, multiplyButton, divideButton, calculateButton;
    private String operation = "";
    private Calculator calculator;

    public CalculatorGUI() {
        calculator = new Calculator();

        // 🪟 Fenêtre
        frame = new JFrame("Calculatrice");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 250);
        frame.setLocationRelativeTo(null);

        // 🧱 Panneau principal
        panel = new JPanel(new GridLayout(6, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        // 🖋️ Champs
        firstNumberField = new JTextField(10);
        secondNumberField = new JTextField(10);
        resultField = new JTextField(10);
        resultField.setEditable(false);

        Font textFont = new Font("Arial", Font.PLAIN, 15);
        firstNumberField.setFont(textFont);
        secondNumberField.setFont(textFont);
        resultField.setFont(textFont);
        resultField.setBackground(new Color(245, 245, 245));

        // 🔘 Boutons
        plusButton = createButton("+");
        minusButton = createButton("-");
        multiplyButton = createButton("*");
        divideButton = createButton("/");
        calculateButton = new JButton("Calculer");

        calculateButton.setFont(new Font("Arial", Font.BOLD, 14));
        calculateButton.setBackground(new Color(220, 220, 220));
        calculateButton.setFocusPainted(false);
        calculateButton.addActionListener(this);

        // 🔗 Liaisons
        plusButton.addActionListener(this);
        minusButton.addActionListener(this);
        multiplyButton.addActionListener(this);
        divideButton.addActionListener(this);

        // 🧩 Placement
        panel.add(new JLabel("Premier numéro :"));
        panel.add(firstNumberField);
        panel.add(new JLabel("Deuxième numéro :"));
        panel.add(secondNumberField);
        panel.add(new JLabel("Opération :"));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(plusButton);
        buttonPanel.add(minusButton);
        buttonPanel.add(multiplyButton);
        buttonPanel.add(divideButton);
        panel.add(buttonPanel);

        panel.add(new JLabel("Résultat :"));
        panel.add(resultField);

        panel.add(new JLabel(""));
        panel.add(calculateButton);

        frame.add(panel);
        frame.setVisible(true);
    }

    // 🔘 Méthode pour créer un bouton simple
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setBackground(new Color(240, 240, 240));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(50, 35));
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(firstNumberField.getText());
            double b = Double.parseDouble(secondNumberField.getText());
            double result = 0;

            if (e.getSource() == plusButton) {
                operation = "+";
            } else if (e.getSource() == minusButton) {
                operation = "-";
            } else if (e.getSource() == multiplyButton) {
                operation = "*";
            } else if (e.getSource() == divideButton) {
                operation = "/";
            } else if (e.getSource() == calculateButton) {
                if (operation.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Choisissez une opération avant de calculer !");
                    return;
                }

                switch (operation) {
                    case "+": result = calculator.add(a, b); break;
                    case "-": result = calculator.subtract(a, b); break;
                    case "*": result = calculator.multiply(a, b); break;
                    case "/": result = calculator.divide(a, b); break;
                }

                resultField.setText(String.valueOf(result));
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Veuillez entrer des numéros valides.");
        } catch (ArithmeticException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Une erreur inattendue est survenue.");
        }
    }
}
