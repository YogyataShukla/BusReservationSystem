import javax.swing.*;

public class CancelTicketFrame extends JFrame {
    public CancelTicketFrame() {
        setTitle("Cancel Ticket");
        setSize(300, 200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JLabel ticketIdLabel = new JLabel("Ticket ID:");
        JTextField ticketField = new JTextField(10);
        JButton cancelBtn = new JButton("Cancel");

        cancelBtn.addActionListener(e -> {
            String ticketId = ticketField.getText();
            // Add ticket cancellation logic here
            JOptionPane.showMessageDialog(this, "Ticket " + ticketId + " Cancelled");
        });

        panel.add(ticketIdLabel);
        panel.add(ticketField);
        panel.add(cancelBtn);

        add(panel);
        setVisible(true);
    }
}