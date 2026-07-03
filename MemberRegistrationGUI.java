// Requires UCanAccess and dependencies on classpath:
//   ucanaccess-5.0.1.jar, jackcess-3.0.1.jar,
//   hsqldb-2.7.2.jar, commons-lang3-3.12.0.jar, commons-logging-1.2.jar

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MemberRegistrationGUI extends JFrame {

    private final JTextField txtMemberId, txtFullName, txtNIN, txtPhone, txtDeposit;
    private final DatabaseManager dbManager;

    public MemberRegistrationGUI() {
        super("Wazalendo SACCO - Member Registration");
        dbManager = new DatabaseManager();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 320);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("  Member ID:"));
        txtMemberId = new JTextField();
        add(txtMemberId);

        add(new JLabel("  Full Name:"));
        txtFullName = new JTextField();
        add(txtFullName);

        add(new JLabel("  National ID (NIN):"));
        txtNIN = new JTextField();
        add(txtNIN);

        add(new JLabel("  Phone Number:"));
        txtPhone = new JTextField();
        add(txtPhone);

        add(new JLabel("  Initial Deposit (UGX):"));
        txtDeposit = new JTextField();
        add(txtDeposit);

        JButton btnRegister = new JButton("Register");
        JButton btnClear = new JButton("Clear");
        JButton btnExit = new JButton("Exit");

        btnRegister.addActionListener(this::registerAction);
        btnClear.addActionListener(e -> clearFields());
        btnExit.addActionListener(e -> System.exit(0));

        add(btnRegister);
        add(btnClear);
        add(btnExit);

        dbManager.createTable();
    }

    private void registerAction(ActionEvent e) {
        String memberId = txtMemberId.getText().trim();
        String fullName = txtFullName.getText().trim();
        String nin = txtNIN.getText().trim();
        String phone = txtPhone.getText().trim();
        String depositStr = txtDeposit.getText().trim();

        if (memberId.isEmpty() || fullName.isEmpty() || nin.isEmpty()
                || phone.isEmpty() || depositStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All fields are required.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (nin.length() != 14) {
            JOptionPane.showMessageDialog(this,
                    "NIN must be exactly 14 characters.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this,
                    "Phone number must be exactly 10 digits.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double deposit;
        try {
            deposit = Double.parseDouble(depositStr);
            if (deposit <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Deposit must be a positive number.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean success = dbManager.insertMember(memberId, fullName, nin, phone, deposit);
        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Member registered successfully!\n\n"
                    + "Member ID: " + memberId + "\n"
                    + "Name: " + fullName + "\n"
                    + "NIN: " + nin + "\n"
                    + "Phone: " + phone + "\n"
                    + "Deposit: UGX " + String.format("%,.0f", deposit),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Registration failed. Check database connection.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtMemberId.setText("");
        txtFullName.setText("");
        txtNIN.setText("");
        txtPhone.setText("");
        txtDeposit.setText("");
    }
}
