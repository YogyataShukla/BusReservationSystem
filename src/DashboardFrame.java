import javax.swing.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JButton bookBtn = new JButton("Book Ticket");
        JButton cancelBtn = new JButton("Cancel Ticket");
        JButton exitBtn = new JButton("Exit");

        bookBtn.addActionListener(e -> new BookTicketFrame());
        cancelBtn.addActionListener(e -> new CancelTicketFrame());
        exitBtn.addActionListener(e -> System.exit(0));

        panel.add(bookBtn);
        panel.add(cancelBtn);
        panel.add(exitBtn);

        add(panel);
        setVisible(true);
    }
}