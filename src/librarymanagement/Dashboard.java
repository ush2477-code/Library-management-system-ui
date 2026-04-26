package librarymanagement;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Library Dashboard");
        setSize(600,300);
        setLayout(new FlowLayout());

        JButton addBook = new JButton("Add Book");
        JButton viewBooks = new JButton("View Books");
        JButton issueBook = new JButton("Issue Book");
        JButton viewIssued = new JButton("View Issued");
        JButton returnBook = new JButton("Return Book");

        add(addBook);
        add(viewBooks);
        add(issueBook);
        add(viewIssued);
        add(returnBook);

        addBook.addActionListener(e -> new AddBook());
        viewBooks.addActionListener(e -> new ViewBooks());
        issueBook.addActionListener(e -> new IssueBook());
        viewIssued.addActionListener(e -> new ViewIssued());
        returnBook.addActionListener(e -> new ReturnBook());

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
