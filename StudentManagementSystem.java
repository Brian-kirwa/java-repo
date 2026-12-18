import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame {

    private final Color DARK = new Color(25, 35, 55);
    private final Color BLUE = new Color(45, 110, 190);
    private final Color BACKGROUND = new Color(245, 247, 250);
    private final Color WHITE = Color.WHITE;

    private JPanel content;

    public StudentManagementSystem() {

        setTitle("Student Management System");
        setSize(1250, 800);
        setMinimumSize(new Dimension(1050, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        createSidebar();

        content = new JPanel(new BorderLayout());
        content.setBackground(BACKGROUND);

        add(content, BorderLayout.CENTER);

        showDashboard();

        setVisible(true);
    }

    // ================= SIDEBAR =================

    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(260, 800));
        sidebar.setBackground(DARK);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("STUDENT SYSTEM");
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setBorder(BorderFactory.createEmptyBorder(35, 20, 40, 10));

        sidebar.add(title);

        addMenuButton(sidebar, "Dashboard", this::showDashboard);
        addMenuButton(sidebar, "Register Student", this::showRegister);
        addMenuButton(sidebar, "View Students", this::showStudents);
        addMenuButton(sidebar, "Search Student", this::searchStudent);
        addMenuButton(sidebar, "Update Student", this::updateStudent);
        addMenuButton(sidebar, "Delete Student", this::deleteStudent);

        sidebar.add(Box.createVerticalGlue());

        addMenuButton(sidebar, "Exit", this::exitApplication);

        sidebar.add(Box.createVerticalStrut(25));

        add(sidebar, BorderLayout.WEST);
    }

    private void addMenuButton(JPanel sidebar, String text, Runnable action) {

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(240, 55));
        button.setPreferredSize(new Dimension(240, 55));

        button.setFont(new Font("Arial", Font.BOLD, 17));
        button.setForeground(WHITE);
        button.setBackground(DARK);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> action.run());

        sidebar.add(button);
    }

    // ================= HEADER =================

    private JPanel createHeader(String heading) {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(WHITE);
        header.setBorder(
            BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        JLabel title = new JLabel(heading);

        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(DARK);

        header.add(title, BorderLayout.WEST);

        return header;
    }

    // ================= DASHBOARD =================

    private void showDashboard() {

        content.removeAll();

        content.add(createHeader("Dashboard"), BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 25));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(35, 35, 35, 35)
        );

        JLabel welcome = new JLabel(
            "<html><h1>Welcome to Student Management System</h1>"
            + "<p style='font-size:16px;'>"
            + "Here is an overview of your student records."
            + "</p></html>"
        );

        welcome.setFont(new Font("Arial", Font.PLAIN, 19));

        mainPanel.add(welcome, BorderLayout.NORTH);

        JPanel statistics = new JPanel(new GridLayout(2, 2, 25, 25));
        statistics.setBackground(BACKGROUND);

        int totalStudents = 0;
        int maleStudents = 0;
        int femaleStudents = 0;
        int totalCourses = 0;

        String sql = "SELECT "
            + "COUNT(*) AS total, "
            + "SUM(CASE WHEN LOWER(gender) = 'male' THEN 1 ELSE 0 END) AS males, "
            + "SUM(CASE WHEN LOWER(gender) = 'female' THEN 1 ELSE 0 END) AS females, "
            + "COUNT(DISTINCT course) AS courses "
            + "FROM students";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()
        ) {

            if (result.next()) {

                totalStudents = result.getInt("total");
                maleStudents = result.getInt("males");
                femaleStudents = result.getInt("females");
                totalCourses = result.getInt("courses");
            }

        } catch (SQLException ex) {

            showError(ex);
        }

        statistics.add(
            createStatCard("TOTAL STUDENTS",
                String.valueOf(totalStudents),
                BLUE)
        );

        statistics.add(
            createStatCard("MALE STUDENTS",
                String.valueOf(maleStudents),
                new Color(25, 150, 120))
        );

        statistics.add(
            createStatCard("FEMALE STUDENTS",
                String.valueOf(femaleStudents),
                new Color(180, 90, 160))
        );

        statistics.add(
            createStatCard("TOTAL COURSES",
                String.valueOf(totalCourses),
                new Color(220, 145, 45))
        );

        mainPanel.add(statistics, BorderLayout.CENTER);

        content.add(mainPanel, BorderLayout.CENTER);

        refreshContent();
    }

    private JPanel createStatCard(String title, String value, Color accent) {

        JPanel card = new JPanel(new BorderLayout(10, 15));

        card.setBackground(WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 6, 0, 0, accent),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
            )
        );

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 17));
        heading.setForeground(Color.GRAY);

        JLabel number = new JLabel(value);
        number.setFont(new Font("Arial", Font.BOLD, 42));
        number.setForeground(accent);

        card.add(heading, BorderLayout.NORTH);
        card.add(number, BorderLayout.CENTER);

        return card;
    }

    // ================= REGISTER STUDENT =================

    private void showRegister() {

        content.removeAll();

        content.add(createHeader("Register Student"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(0, 2, 20, 18));
        form.setBackground(WHITE);
        form.setBorder(
            BorderFactory.createEmptyBorder(35, 45, 35, 45)
        );

        JTextField name = createTextField();
        JTextField registration = createTextField();
        JTextField course = createTextField();
        JTextField phone = createTextField();
        JTextField year = createTextField();
        JTextField semester = createTextField();
        JTextField email = createTextField();

        JComboBox<String> gender = new JComboBox<>(
            new String[]{"Male", "Female", "Other"}
        );

        gender.setFont(new Font("Arial", Font.PLAIN, 18));

        addFormField(form, "Student Name:", name);
        addFormField(form, "Registration Number:", registration);
        addFormField(form, "Course:", course);
        addFormField(form, "Phone Number:", phone);
        addFormField(form, "Year of Study:", year);
        addFormField(form, "Semester:", semester);
        addFormField(form, "Email:", email);
        addFormField(form, "Gender:", gender);

        JButton save = createButton("REGISTER STUDENT");

        form.add(new JLabel(""));
        form.add(save);

        save.addActionListener(e -> {

            if (
                name.getText().trim().isEmpty()
                || registration.getText().trim().isEmpty()
                || course.getText().trim().isEmpty()
            ) {

                JOptionPane.showMessageDialog(
                    this,
                    "Name, registration number and course are required."
                );

                return;
            }

            int studyYear;

            try {

                studyYear = Integer.parseInt(year.getText().trim());

                if (studyYear < 1) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid year of study."
                );

                return;
            }

            String sql = "INSERT INTO students "
                + "(name, registration_number, course, phone, "
                + "year_of_study, semester, email, gender) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
            ) {

                statement.setString(1, name.getText().trim());
                statement.setString(2, registration.getText().trim());
                statement.setString(3, course.getText().trim());
                statement.setString(4, phone.getText().trim());
                statement.setInt(5, studyYear);
                statement.setString(6, semester.getText().trim());
                statement.setString(7, email.getText().trim());
                statement.setString(8, gender.getSelectedItem().toString());

                statement.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "Student registered successfully!"
                );

                showDashboard();

            } catch (SQLException ex) {

                showError(ex);
            }
        });

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(BACKGROUND);
        wrapper.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        wrapper.add(form, BorderLayout.NORTH);

        content.add(wrapper, BorderLayout.CENTER);

        refreshContent();
    }

    // ================= VIEW STUDENTS =================

    private void showStudents() {

        content.removeAll();

        content.add(createHeader("All Registered Students"), BorderLayout.NORTH);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(BACKGROUND);
        main.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        String[] columns = {
            "ID",
            "Name",
            "Registration Number",
            "Course",
            "Phone",
            "Year",
            "Semester",
            "Email",
            "Gender"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);

        styleTable(table);

        loadStudents(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton refresh = createButton("REFRESH TABLE");

        refresh.addActionListener(e -> loadStudents(model));

        main.add(scrollPane, BorderLayout.CENTER);
        main.add(refresh, BorderLayout.SOUTH);

        content.add(main, BorderLayout.CENTER);

        refreshContent();
    }

    private void loadStudents(DefaultTableModel model) {

        model.setRowCount(0);

        String sql = "SELECT * FROM students ORDER BY id DESC";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()
        ) {

            while (result.next()) {

                model.addRow(new Object[]{
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("registration_number"),
                    result.getString("course"),
                    result.getString("phone"),
                    result.getInt("year_of_study"),
                    result.getString("semester"),
                    result.getString("email"),
                    result.getString("gender")
                });
            }

        } catch (SQLException ex) {

            showError(ex);
        }
    }

    // ================= SEARCH STUDENT =================

    private void searchStudent() {

        String search = JOptionPane.showInputDialog(
            this,
            "Enter Student ID or Registration Number:"
        );

        if (search == null || search.trim().isEmpty()) {
            return;
        }

        String sql = "SELECT * FROM students "
            + "WHERE CAST(id AS CHAR) = ? "
            + "OR registration_number = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, search.trim());
            statement.setString(2, search.trim());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    String details =
                        "STUDENT DETAILS\n\n"
                        + "ID: " + result.getInt("id") + "\n"
                        + "Name: " + result.getString("name") + "\n"
                        + "Registration Number: "
                        + result.getString("registration_number") + "\n"
                        + "Course: " + result.getString("course") + "\n"
                        + "Phone: " + result.getString("phone") + "\n"
                        + "Year: " + result.getInt("year_of_study") + "\n"
                        + "Semester: " + result.getString("semester") + "\n"
                        + "Email: " + result.getString("email") + "\n"
                        + "Gender: " + result.getString("gender");

                    JTextArea area = new JTextArea(details);

                    area.setFont(new Font("Arial", Font.PLAIN, 18));
                    area.setEditable(false);
                    area.setMargin(new Insets(15, 15, 15, 15));

                    JOptionPane.showMessageDialog(
                        this,
                        new JScrollPane(area),
                        "Search Result",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "No student found."
                    );
                }
            }

        } catch (SQLException ex) {

            showError(ex);
        }
    }

    // ================= UPDATE STUDENT =================

    private void updateStudent() {

        String input = JOptionPane.showInputDialog(
            this,
            "Enter the Student ID to update:"
        );

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        int id;

        try {

            id = Integer.parseInt(input.trim());

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid numeric Student ID."
            );

            return;
        }

        String sql = "SELECT * FROM students WHERE id = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    JTextField name = createTextField();
                    JTextField registration = createTextField();
                    JTextField course = createTextField();
                    JTextField phone = createTextField();
                    JTextField year = createTextField();
                    JTextField semester = createTextField();
                    JTextField email = createTextField();

                    JComboBox<String> gender = new JComboBox<>(
                        new String[]{"Male", "Female", "Other"}
                    );

                    gender.setFont(new Font("Arial", Font.PLAIN, 17));

                    name.setText(result.getString("name"));
                    registration.setText(result.getString("registration_number"));
                    course.setText(result.getString("course"));
                    phone.setText(result.getString("phone"));
                    year.setText(String.valueOf(result.getInt("year_of_study")));
                    semester.setText(result.getString("semester"));
                    email.setText(result.getString("email"));
                    gender.setSelectedItem(result.getString("gender"));

                    JPanel panel = new JPanel(new GridLayout(0, 2, 10, 12));

                    addFormField(panel, "Name:", name);
                    addFormField(panel, "Registration Number:", registration);
                    addFormField(panel, "Course:", course);
                    addFormField(panel, "Phone:", phone);
                    addFormField(panel, "Year:", year);
                    addFormField(panel, "Semester:", semester);
                    addFormField(panel, "Email:", email);
                    addFormField(panel, "Gender:", gender);

                    int choice = JOptionPane.showConfirmDialog(
                        this,
                        panel,
                        "Update Student Information",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                    );

                    if (choice != JOptionPane.OK_OPTION) {
                        return;
                    }

                    int studyYear;

                    try {

                        studyYear = Integer.parseInt(year.getText().trim());

                        if (studyYear < 1) {
                            throw new NumberFormatException();
                        }

                    } catch (NumberFormatException ex) {

                        JOptionPane.showMessageDialog(
                            this,
                            "Enter a valid year of study."
                        );

                        return;
                    }

                    String updateSQL = "UPDATE students SET "
                        + "name = ?, registration_number = ?, course = ?, "
                        + "phone = ?, year_of_study = ?, semester = ?, "
                        + "email = ?, gender = ? WHERE id = ?";

                    try (
                        PreparedStatement updateStatement =
                            connection.prepareStatement(updateSQL)
                    ) {

                        updateStatement.setString(1, name.getText().trim());
                        updateStatement.setString(2, registration.getText().trim());
                        updateStatement.setString(3, course.getText().trim());
                        updateStatement.setString(4, phone.getText().trim());
                        updateStatement.setInt(5, studyYear);
                        updateStatement.setString(6, semester.getText().trim());
                        updateStatement.setString(7, email.getText().trim());
                        updateStatement.setString(8, gender.getSelectedItem().toString());
                        updateStatement.setInt(9, id);

                        updateStatement.executeUpdate();

                        JOptionPane.showMessageDialog(
                            this,
                            "Student information updated successfully!"
                        );
                    }

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Student ID not found."
                    );
                }
            }

        } catch (SQLException ex) {

            showError(ex);
        }
    }

    // ================= DELETE STUDENT =================

    private void deleteStudent() {

        String input = JOptionPane.showInputDialog(
            this,
            "Enter Student ID or Registration Number to delete:"
        );

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        String sql = "SELECT * FROM students "
            + "WHERE CAST(id AS CHAR) = ? "
            + "OR registration_number = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, input.trim());
            statement.setString(2, input.trim());

            int studentId;

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Student not found."
                    );

                    return;
                }

                studentId = result.getInt("id");

                String studentName = result.getString("name");

                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete "
                    + studentName + "?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            String deleteSQL = "DELETE FROM students WHERE id = ?";

            try (
                PreparedStatement deleteStatement =
                    connection.prepareStatement(deleteSQL)
            ) {

                deleteStatement.setInt(1, studentId);
                deleteStatement.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "Student deleted successfully!"
                );
            }

        } catch (SQLException ex) {

            showError(ex);
        }
    }

    // ================= FORM HELPERS =================

    private JTextField createTextField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Arial", Font.PLAIN, 18));
        field.setPreferredSize(new Dimension(300, 42));

        return field;
    }

    private void addFormField(
        JPanel panel,
        String label,
        JComponent component
    ) {

        JLabel heading = new JLabel(label);

        heading.setFont(new Font("Arial", Font.BOLD, 17));

        panel.add(heading);
        panel.add(component);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 17));
        button.setForeground(WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(220, 50));

        return button;
    }

    private void styleTable(JTable table) {

        table.setFont(new Font("Arial", Font.PLAIN, 15));
        table.setRowHeight(42);
        table.setSelectionBackground(new Color(210, 230, 250));
        table.setSelectionForeground(Color.BLACK);

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        table.getTableHeader().setBackground(DARK);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setPreferredSize(
            new Dimension(100, 45)
        );

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    }

    // ================= GENERAL HELPERS =================

    private void refreshContent() {

        content.revalidate();
        content.repaint();
    }

    private void showError(SQLException ex) {

        JOptionPane.showMessageDialog(
            this,
            "Database error:\n" + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    private void exitApplication() {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit?",
            "Exit Application",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new StudentManagementSystem()
        );
    }
}
//javac -cp ".:lib/*" StudentManagementSystem.java
//java -cp ".:lib/*" StudentManagementSystem
//student management system