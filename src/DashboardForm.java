import javax.swing.*;

public class DashboardForm extends JFrame {

    private JPanel panel1;
    private JButton registerBtn;
    private JButton bookingBtn;
    private JButton rentalBtn;
    private JButton maintenanceBtn;
    private JButton logoutBtn;
    private JLabel titleLabel;

    public DashboardForm() {

        setTitle("Car Rental Dashboard");
        setContentPane(panel1);
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // BUTTON ACTIONS
        registerBtn.addActionListener(e -> openRegister());
        bookingBtn.addActionListener(e -> openBookings());
        rentalBtn.addActionListener(e -> openRental());
        maintenanceBtn.addActionListener(e -> openMaintenance());
        logoutBtn.addActionListener(e -> logout());
    }

    private void openRegister() {
        new CarRentalForm().setVisible(true);
    }

    private void openBookings() {
        JOptionPane.showMessageDialog(this, "Manage Bookings Form Coming Soon");
    }

    private void openRental() {
        JOptionPane.showMessageDialog(this, "Rental Duration Form Coming Soon");
    }

    private void openMaintenance() {
        JOptionPane.showMessageDialog(this, "Maintenance Records Form Coming Soon");
    }

    private void logout() {
        JOptionPane.showMessageDialog(this, "Logged Out");
        new LoginForm().setVisible(true);
        dispose();
    }



    public static void main(String[] args) {
        new DashboardForm().setVisible(true);
    }
}