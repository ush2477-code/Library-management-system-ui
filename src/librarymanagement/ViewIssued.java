package librarymanagement;

import javax.swing.*;
import java.sql.*;

public class ViewIssued extends JFrame {

    JTextArea area;

    public ViewIssued() {
        setTitle("Issued Books");
        setSize(400,300);

        area = new JTextArea();
        add(new JScrollPane(area));

        loadIssued();
        setVisible(true);
    }

    void loadIssued() {
        try (Connection con = DBConnection.getConnection()) {

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM issued");

            while (rs.next()) {
                area.append(
                    "ID: " + rs.getInt("id") +
                    " | Student: " + rs.getString("student") +
                    " | Book ID: " + rs.getInt("book_id") + "\n"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
