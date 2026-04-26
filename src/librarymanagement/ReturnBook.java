package librarymanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ReturnBook extends JFrame implements ActionListener {

    JTextField bookId;

    public ReturnBook() {
        setTitle("Return Book");
        setSize(300,150);
        setLayout(new GridLayout(2,2));

        bookId = new JTextField();
        add(new JLabel("Book ID:")); add(bookId);

        JButton btn = new JButton("Return");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "DELETE FROM issued WHERE book_id=?"
            );

            pst.setInt(1, Integer.parseInt(bookId.getText()));
            pst.executeUpdate();

            PreparedStatement update = con.prepareStatement(
                "UPDATE books SET status='Available' WHERE id=?"
            );

            update.setInt(1, Integer.parseInt(bookId.getText()));
            update.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Returned");
            dispose();
            new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}