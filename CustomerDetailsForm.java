import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerDetailsForm extends JFrame {

    private JTextField firstNameField, lastNameField, emailField, phoneField, addressField;
    private JTextArea customerDetailTextArea;

    public CustomerDetailsForm() {
        setTitle("Customer Details Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createForm();

        setVisible(true);
    }

    private void createForm() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));

        panel.add(new JLabel("First Name:"));
        firstNameField = new JTextField();
        panel.add(firstNameField);

        panel.add(new JLabel("Last Name:"));
        lastNameField = new JTextField();
        panel.add(lastNameField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(new JLabel("Phone Number:"));
        phoneField = new JTextField();
        panel.add(phoneField);

        panel.add(new JLabel("Address:"));
        addressField = new JTextField();
        panel.add(addressField);

        customerDetailTextArea = new JTextArea();
        customerDetailTextArea.setEditable(false); // Make it non-editabl


        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitForm();
            }
        });

        panel.add(submitButton);

        add(panel);
    }

//    private void submitForm() {
//        String firstName = firstNameField.getText();
//        String lastName = lastNameField.getText();
//        String email = emailField.getText();
//        String phone = phoneField.getText();
//        String address = addressField.getText();
//
//        customerDetailTextArea.setText("Customer details submitted:\n"
//                + "First Name: " + firstName + "\n"
//                + "Last Name: " + lastName + "\n"
//                + "Email: " + email + "\n"
//                + "Phone Number: " + phone + "\n"
//                + "Address: " + address);
//
//        data_saver.saves(customerDetailTextArea);
//
//        Cafe_sys.main(null);
//        dispose();
//    }

    
    private void submitForm() {
    String firstName = firstNameField.getText();
    String lastName = lastNameField.getText();
    String email = emailField.getText();
    String phone = phoneField.getText();
    String address = addressField.getText();

    // Validate email
    if (!isValidEmail(email)) {
        JOptionPane.showMessageDialog(this, "Invalid email address", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Validate phone number
    if (!isValidPhoneNumber(phone)) {
        JOptionPane.showMessageDialog(this, "Invalid phone number", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    customerDetailTextArea.setText("Customer details submitted:\n"
            + "First Name: " + firstName + "\n"
            + "Last Name: " + lastName + "\n"
            + "Email: " + email + "\n"
            + "Phone Number: " + phone + "\n"
            + "Address: " + address);

    // Assuming data_saver.saves(customerDetailTextArea) and Cafe_sys.main(null) are valid methods
    data_saver.saves(customerDetailTextArea);
    Cafe_sys.main(null);
    dispose();
}

private boolean isValidEmail(String email) {
    // Use a regular expression for basic email validation
    String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    return email.matches(emailRegex);
}

private boolean isValidPhoneNumber(String phone) {
    // Use a regular expression for basic phone number validation
    String phoneRegex = "^[0-9]{11}$";
    return phone.matches(phoneRegex);
}


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CustomerDetailsForm();
            }
        });
    }
}
