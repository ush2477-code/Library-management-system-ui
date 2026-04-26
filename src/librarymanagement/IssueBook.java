package librarymanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class IssueBook extends JFrame implements ActionListener {

    JTextField student, bookId;

    public IssueBook() {
        setTitle("Issue Book");
        setSize(300,200);
        setLayout(new GridLayout(3,2));

        student = new JTextField();
        bookId = new JTextField();

        add(new JLabel("Student Name:")); add(student);
        add(new JLabel("Book ID:")); add(bookId);

        JButton btn = new JButton("Issue");
        btn.addActionListener(this);
        add(btn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO issued (student, book_id) VALUES (?, ?)"
            );

            pst.setString(1, student.getText());
            pst.setInt(2, Integer.parseInt(bookId.getText()));
            pst.executeUpdate();

            PreparedStatement update = con.prepareStatement(
                "UPDATE books SET status='Issued' WHERE id=?"
            );

            update.setInt(1, Integer.parseInt(bookId.getText()));
            update.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Issued");
            dispose();
            new Dashboard();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
