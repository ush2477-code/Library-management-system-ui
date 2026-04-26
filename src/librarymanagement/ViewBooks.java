package librarymanagement;

import javax.swing.*;
import java.sql.*;

public class ViewBooks extends JFrame {

    JTextArea area;

    public ViewBooks() {
        setTitle("Books");
        setSize(400,300);

        area = new JTextArea();
        add(new JScrollPane(area));

        loadBooks();
        setVisible(true);
    }

    void loadBooks() {
        try (Connection con = DBConnection.getConnection()) {

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM books");

            while (rs.next()) {
                area.append(
                    "ID: " + rs.getInt("id") +
                    " | Name: " + rs.getString("name") +
                    " | Author: " + rs.getString("author") +
                    " | Status: " + rs.getString("status") + "\n"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
