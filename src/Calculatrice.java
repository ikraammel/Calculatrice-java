import javax.swing.*;
import java.awt.*;

public class Calculatrice extends JFrame {
    private String operateur = "";
    private double num1 = 0;
    private double ans = 0;
    private boolean nv_operation = false;

    public Calculatrice() {
        setTitle("Calculatrice");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        JTextField ecran = new JTextField();
        ecran.setEditable(false);
        ecran.setFont(new Font("Arial", Font.BOLD, 30));
        ecran.setHorizontalAlignment(JTextField.RIGHT);
        add(ecran, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 5, 5, 5));
        add(panel, BorderLayout.CENTER);

        String[] boutons = {
                "7", "8", "9", "DEL", "AC",
                "4", "5", "6", "*", "/",
                "1", "2", "3", "+", "-",
                "0", ".", "=", "Ans"
        };

        for (String b : boutons) {
            JButton btn = new JButton(b);
            btn.setFont(new Font("Arial", Font.BOLD, 25));
            btn.addActionListener(e -> {
                String textButton = e.getActionCommand();
                String current = ecran.getText();

                // 1. Nombres et point décimal
                if (textButton.matches("[0-9]") || textButton.equals(".")) {
                    if (nv_operation) {
                        ecran.setText(""); // efface le résultat précédent
                        nv_operation = false;
                    }
                    ecran.setText(ecran.getText() + textButton);

                    // 2. Opérateurs + * /
                } else if (textButton.equals("+") || textButton.equals("*") || textButton.equals("/")) {
                    if (nv_operation) {
                        num1 = Double.parseDouble(current);
                        nv_operation = false;
                    }
                    if (!current.isEmpty() && !"+-*/".contains("" + current.charAt(current.length() - 1))) {
                        operateur = textButton;
                        num1 = Double.parseDouble(current);
                        ecran.setText(current + textButton);
                    }

                    // 3. Gestion du - pour nombre négatif ou opérateur
                } else if (textButton.equals("-")) {
                    if (current.isEmpty() || "+-*/".contains("" + current.charAt(current.length() - 1))) {
                        // signe moins pour nombre négatif
                        ecran.setText(current + "-");
                    } else if (!current.isEmpty() && !nv_operation) {
                        // opérateur -
                        operateur = "-";
                        num1 = Double.parseDouble(current);
                        ecran.setText(current + "-");
                    } else if (nv_operation) {
                        // continuer une opération après un résultat
                        operateur = "-";
                        num1 = Double.parseDouble(current);
                        ecran.setText(current + "-");
                        nv_operation = false;
                    }

                    // 4. Calcul =
                } else if (textButton.equals("=")) {
                    try {
                        if (operateur.isEmpty()) return;

                        int indexOperateur = current.indexOf(operateur, 1); // ignore le signe initial
                        if (indexOperateur == -1) return;

                        double num2 = Double.parseDouble(current.substring(indexOperateur + 1));
                        double resultat = 0;

                        switch (operateur) {
                            case "+": resultat = num1 + num2; break;
                            case "-": resultat = num1 - num2; break;
                            case "*": resultat = num1 * num2; break;
                            case "/":
                                if (num2 != 0) resultat = num1 / num2;
                                else {
                                    ecran.setText("Math ERROR");
                                    return;
                                }
                                break;
                        }

                        ecran.setText(String.valueOf(resultat));
                        ans = resultat;
                        nv_operation = true;
                        operateur = "";

                    } catch (NumberFormatException ex) {
                        ecran.setText("Error");
                    }

                    // 5. Réinitialisation
                } else if (textButton.equals("AC")) {
                    ecran.setText("");
                    num1 = 0;
                    operateur = "";
                    nv_operation = false;

                    // Suppression d'un caractère
                } else if (textButton.equals("DEL")) {
                    if (!current.isEmpty()) {
                        ecran.setText(current.substring(0, current.length() - 1));
                    }

                    // Récupération de la dernière réponse
                } else if (textButton.equals("Ans")) {
                    if (nv_operation) {
                        ecran.setText("");
                        nv_operation = false;
                    }
                    ecran.setText(ecran.getText() + ans);
                }
            });
            panel.add(btn);
        }

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculatrice::new);
    }
}
