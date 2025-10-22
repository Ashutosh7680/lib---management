import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class LibraryManagementApp extends JFrame {
    private DefaultListModel<String> bookListModel = new DefaultListModel<>();
    private JList<String> bookList = new JList<>(bookListModel);
    private JTextField titleField = new JTextField(15);
    private JTextField authorField = new JTextField(15);
    private JTextField searchField = new JTextField(15);
    private java.util.List<Book> books = new ArrayList<>();

    public LibraryManagementApp() {
        setTitle("Library Management App");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Title:"));
        topPanel.add(titleField);
        topPanel.add(new JLabel("Author:"));
        topPanel.add(authorField);
        JButton addButton = new JButton("Add Book");
        topPanel.add(addButton);
        add(topPanel, BorderLayout.NORTH);

        add(new JScrollPane(bookList), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(new JLabel("Search:"));
        bottomPanel.add(searchField);
        JButton searchButton = new JButton("Search");
        bottomPanel.add(searchButton);
        JButton resetButton = new JButton("Reset");
        bottomPanel.add(resetButton);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBook());
        searchButton.addActionListener(e -> searchBooks());
        resetButton.addActionListener(e -> resetList());

        setVisible(true);
    }

    private void addBook() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        if (!title.isEmpty() && !author.isEmpty()) {
            Book book = new Book(title, author);
            books.add(book);
            bookListModel.addElement(book.toString());
            titleField.setText("");
            authorField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Please enter both title and author.");
        }
    }

    private void searchBooks() {
        String query = searchField.getText().trim().toLowerCase();
        bookListModel.clear();
        for (Book book : books) {
            if (book.title.toLowerCase().contains(query) || book.author.toLowerCase().contains(query)) {
                bookListModel.addElement(book.toString());
            }
        }
    }

    private void resetList() {
        bookListModel.clear();
        for (Book book : books) {
            bookListModel.addElement(book.toString());
        }
        searchField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LibraryManagementApp::new);
    }

    static class Book {
        String title, author;
        Book(String title, String author) {
            this.title = title;
            this.author = author;
        }
        public String toString() {
            return title + " by " + author;
        }
    }
}
