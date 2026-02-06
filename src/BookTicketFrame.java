import javax.swing.*;

public class BookTicketFrame extends JFrame {
    public BookTicketFrame() {
        setTitle("Book Ticket");
        setSize(300, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JLabel nameLabel = new JLabel("Passenger Name:");
        JTextField nameField = new JTextField(15);

        JLabel busNoLabel = new JLabel("Bus No:");
        JTextField busNoField = new JTextField(10);

        JButton bookBtn = new JButton("Book");

        bookBtn.addActionListener(e -> {
            String name = nameField.getText();
            String busNo = busNoField.getText();
            // Add ticket booking logic here (e.g., save to file/db)
            JOptionPane.showMessageDialog(this, "Ticket Booked for " + name);
        });

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(busNoLabel);
        panel.add(busNoField);
        panel.add(bookBtn);

        add(panel);
        setVisible(true);
}
}