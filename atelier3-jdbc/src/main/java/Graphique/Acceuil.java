package Graphique;

import Logique.Employee;
import Logique.EmployeeDAO;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Ecran principal de l'atelier 3 (2-tiers : Swing = tiers graphique).
 * Affiche la liste des employes (demo.employee) et permet le rafraichissement.
 */
public class Acceuil extends JFrame {
    private final EmployeeDAO dao = new EmployeeDAO();
    private final JTextArea zone = new JTextArea(15, 40);
    private final JTextField champId = new JTextField(10);

    public Acceuil() {
        super("BookWise - Atelier 3 (JDBC)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        zone.setEditable(false);
        add(new JScrollPane(zone), BorderLayout.CENTER);

        JPanel bas = new JPanel(new GridLayout(1, 4, 5, 5));
        bas.add(new JLabel("EmpID :"));
        bas.add(champId);
        JButton chercher = new JButton("Rechercher");
        chercher.addActionListener(e -> rechercher());
        JButton rafraichir = new JButton("Rafraichir");
        rafraichir.addActionListener(e -> rafraichir());
        bas.add(chercher);
        bas.add(rafraichir);
        add(bas, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        rafraichir();
    }

    private void rafraichir() {
        try {
            List<Employee> list = dao.findAll();
            StringBuilder sb = new StringBuilder();
            for (Employee e : list) sb.append(e).append(System.lineSeparator());
            zone.setText(sb.toString());
        } catch (SQLException ex) {
            afficherErreur(ex);
        }
    }

    private void rechercher() {
        try {
            int id = Integer.parseInt(champId.getText().trim());
            Employee e = dao.findById(id);
            zone.setText(e == null ? "Aucun employe avec EmpID=" + id : e.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "EmpID doit etre un entier.", "Erreur", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            afficherErreur(ex);
        }
    }

    private void afficherErreur(SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Erreur JDBC : " + ex.getMessage() + "\nVerifiez MySQL et sql/bookwise-init.sql",
                "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Acceuil().setVisible(true));
    }
}
