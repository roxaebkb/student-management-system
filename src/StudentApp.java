import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentApp extends JFrame {

    private JTextField nameField, emailField, searchField;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;
    private StudentDAO studentDAO;

    public StudentApp() {
        studentDAO = new StudentDAO();

        setTitle("Student Management System");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Form"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        nameField = new JTextField(30);
        emailField = new JTextField(30);
        searchField = new JTextField(15);

        addFormRow(formPanel, gbc, 0, "Name:", nameField);
        addFormRow(formPanel, gbc, 1, "Email:", emailField);
        addFormRow(formPanel, gbc, 2, "Search ID:", searchField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));

        JButton saveButton = createButton("Save", new Color(52, 120, 220));
        JButton searchButton = createButton("Search", new Color(46, 160, 67));
        JButton updateButton = createButton("Update", new Color(245, 150, 30));
        JButton deleteButton = createButton("Delete", new Color(220, 65, 65));
        JButton displayButton = createButton("Display All", new Color(110, 85, 180));
        JButton clearButton = createButton("Clear", new Color(120, 135, 145));

        buttonPanel.add(saveButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(clearButton);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        String[] columns = {"ID", "Name", "Email"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);

        totalLabel = new JLabel("Total Students: 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 15));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(totalLabel, BorderLayout.SOUTH);

        add(mainPanel);

        saveButton.addActionListener(e -> saveStudent());
        searchButton.addActionListener(e -> searchStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        displayButton.addActionListener(e -> displayAllStudents());
        clearButton.addActionListener(e -> clearFields());

        displayAllStudents();
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(125, 38));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        return button;
    }

    private void saveStudent() {
        Student student = new Student(nameField.getText(), emailField.getText());
        studentDAO.saveStudent(student);
        displayAllStudents();
        clearFields();
    }

    private void searchStudent() {
        int id = Integer.parseInt(searchField.getText());
        Student student = studentDAO.findStudent(id);

        tableModel.setRowCount(0);

        if (student != null) {
            tableModel.addRow(new Object[]{student.getId(), student.getName(), student.getEmail()});
            nameField.setText(student.getName());
            emailField.setText(student.getEmail());
            totalLabel.setText("Total Students: 1");
        } else {
            JOptionPane.showMessageDialog(this, "No student found.");
        }
    }

    private void updateStudent() {
        int id = Integer.parseInt(searchField.getText());

        Student student = new Student();
        student.setId(id);
        student.setName(nameField.getText());
        student.setEmail(emailField.getText());

        studentDAO.updateStudent(student);
        displayAllStudents();
        clearFields();
    }

    private void deleteStudent() {
        int id = Integer.parseInt(searchField.getText());
        studentDAO.deleteStudent(id);
        displayAllStudents();
        clearFields();
    }

    private void displayAllStudents() {
        tableModel.setRowCount(0);

        ArrayList<Student> students = studentDAO.getAllStudents();

        for (Student student : students) {
            tableModel.addRow(new Object[]{student.getId(), student.getName(), student.getEmail()});
        }

        totalLabel.setText("Total Students: " + students.size());
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        searchField.setText("");
    }

    public static void main(String[] args) {
        new StudentApp().setVisible(true);
    }
}