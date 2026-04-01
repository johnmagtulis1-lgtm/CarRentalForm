import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class CarRentalForm extends JFrame {

    private JPanel panel1;

    // Fields
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JComboBox<String> carModelCombo;
    private JTextField daysField;
    private JTextField priceField;
    private JLabel totalLabel;
    private JTextField searchField;

    // Buttons
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;

    // Table
    private JTable table;
    private DefaultTableModel model;

    public CarRentalForm() {
        setTitle("Register Car");
        setContentPane(panel1);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Table columns
        String[] columns = {
                "ID", "Name", "Email", "Phone",
                "Car Model", "Days", "Price/Day", "Total"
        };

        model = new DefaultTableModel(columns, 0);
        table.setModel(model);

        // Sample Cars
        carModelCombo.setModel(new DefaultComboBoxModel<>(
                new String[]{"Toyota", "Honda", "BMW", "Ford"}
        ));

        // ADD
        addButton.addActionListener(e -> addRental());

        // UPDATE
        updateButton.addActionListener(e -> updateRental());

        // DELETE
        deleteButton.addActionListener(e -> deleteRental());

        // TABLE CLICK
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                loadSelectedRow();
            }
        });

        // SEARCH
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                searchTable();
            }
        });
    }

    // ================= METHODS =================

    private void addRental() {
        try {
            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String car = carModelCombo.getSelectedItem().toString();
            int days = Integer.parseInt(daysField.getText());
            double price = Double.parseDouble(priceField.getText());

            double total = days * price;
            totalLabel.setText("Total: " + total);

            model.addRow(new Object[]{
                    model.getRowCount() + 1,
                    name, email, phone,
                    car, days, price, total
            });

            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void updateRental() {
        int row = table.getSelectedRow();

        if (row != -1) {
            model.setValueAt(nameField.getText(), row, 1);
            model.setValueAt(emailField.getText(), row, 2);
            model.setValueAt(phoneField.getText(), row, 3);
            model.setValueAt(carModelCombo.getSelectedItem(), row, 4);
            model.setValueAt(daysField.getText(), row, 5);
            model.setValueAt(priceField.getText(), row, 6);

            double total = Integer.parseInt(daysField.getText())
                    * Double.parseDouble(priceField.getText());

            model.setValueAt(total, row, 7);
        } else {
            JOptionPane.showMessageDialog(this, "Select a row first");
        }
    }

    private void deleteRental() {
        int row = table.getSelectedRow();

        if (row != -1) {
            model.removeRow(row);
        } else {
            JOptionPane.showMessageDialog(this, "Select a row to delete");
        }
    }

    private void loadSelectedRow() {
        int row = table.getSelectedRow();

        nameField.setText(model.getValueAt(row, 1).toString());
        emailField.setText(model.getValueAt(row, 2).toString());
        phoneField.setText(model.getValueAt(row, 3).toString());
        carModelCombo.setSelectedItem(model.getValueAt(row, 4));
        daysField.setText(model.getValueAt(row, 5).toString());
        priceField.setText(model.getValueAt(row, 6).toString());
    }

    private void searchTable() {
        String search = searchField.getText().toLowerCase();

        DefaultTableModel filtered = new DefaultTableModel(
                new String[]{
                        "ID", "Name", "Email", "Phone",
                        "Car Model", "Days", "Price/Day", "Total"
                }, 0
        );

        for (int i = 0; i < model.getRowCount(); i++) {
            String name = model.getValueAt(i, 1).toString().toLowerCase();

            if (name.contains(search)) {
                filtered.addRow(new Object[]{
                        model.getValueAt(i, 0),
                        model.getValueAt(i, 1),
                        model.getValueAt(i, 2),
                        model.getValueAt(i, 3),
                        model.getValueAt(i, 4),
                        model.getValueAt(i, 5),
                        model.getValueAt(i, 6),
                        model.getValueAt(i, 7)
                });
            }
        }

        table.setModel(filtered);
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        daysField.setText("");
        priceField.setText("");
        totalLabel.setText("Total:");
    }

    public static void main(String[] args) {
        new CarRentalForm().setVisible(true);
    }
}
