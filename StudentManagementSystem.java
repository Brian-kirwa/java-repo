import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementSystem extends JFrame {

    private JPanel content;

    private final Color DARK = new Color(25, 35, 55);
    private final Color BLUE = new Color(45, 110, 190);
    private final Color BACKGROUND = new Color(245, 247, 250);

    public StudentManagementSystem() {

        setTitle("Student Management System");
        setSize(1250, 800);
        setMinimumSize(new Dimension(1050, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createSidebar();

        content = new JPanel(new BorderLayout());
        content.setBackground(BACKGROUND);

        add(content, BorderLayout.CENTER);

        showDashboard();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new StudentManagementSystem().setVisible(true);
        });
    }

    // SIDEBAR
    private void createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(new Dimension(260, 800));
        sidebar.setBackground(DARK);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("STUDENT SYSTEM");

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBorder(BorderFactory.createEmptyBorder(35, 20, 45, 10));

        sidebar.add(title);

        String[] buttons = {
            "Dashboard",
            "Register Student",
            "View Students",
            "Search Student",
            "Update Student",
            "Delete Student",
            "Exit"
        };

        for (String name : buttons) {

            JButton button = new JButton(name);

            button.setMaximumSize(new Dimension(240, 55));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setBackground(new Color(40, 55, 80));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.BOLD, 17));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            button.addActionListener(e -> {

                switch (name) {

                    case "Dashboard":
                        showDashboard();
                        break;

                    case "Register Student":
                        showRegistrationForm();
                        break;

                    case "View Students":
                        showStudents();
                        break;

                    case "Search Student":
                        searchStudent();
                        break;

                    case "Update Student":
                        updateStudent();
                        break;

                    case "Delete Student":
                        deleteStudent();
                        break;

                    case "Exit":

                        int answer = JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to exit?",
                            "Confirm Exit",
                            JOptionPane.YES_NO_OPTION
                        );

                        if (answer == JOptionPane.YES_OPTION) {
                            System.exit(0);
                        }

                        break;
                }
            });

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(15));
        }

        add(sidebar, BorderLayout.WEST);
    }

    // HEADER
    private JPanel createHeader(String heading) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JLabel title = new JLabel(heading);

        title.setFont(new Font("Arial", Font.BOLD, 34));
        title.setForeground(DARK);

        JLabel subtitle = new JLabel("Student Management System");

        subtitle.setFont(new Font("Arial", Font.PLAIN, 17));
        subtitle.setForeground(Color.GRAY);

        panel.add(title, BorderLayout.WEST);
        panel.add(subtitle, BorderLayout.EAST);

        return panel;
    }

// DASHBOARD WITH STATISTICS
private void showDashboard() {

    content.removeAll();

    content.add(createHeader("Dashboard"), BorderLayout.NORTH);

    JPanel mainPanel = new JPanel(new BorderLayout(20, 25));
    mainPanel.setBackground(BACKGROUND);
    mainPanel.setBorder(
        BorderFactory.createEmptyBorder(35, 35, 35, 35)
    );

    // WELCOME MESSAGE private void showDashboard() {

        content.removeAll();

        content.add(createHeader("Dashboard"), BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());

        center.setBackground(BACKGROUND);

        JLabel welcome = new JLabel(
            "<html><center>"
            + "<h1 style='font-size:32px;'>Welcome!</h1>"
            + "<h2>Student Management System</h2>"
            + "<p style='font-size:18px;'>Manage student records efficiently.</p>"
            + "<p>Select an option from the left navigation menu.</p>"
            + "</center></html>"
        );

        welcome.setFont(new Font("Arial", Font.PLAIN, 20));

        center.add(welcome);

        content.add(center, BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }

    JLabel welcome = new JLabel(
        "<html><h1>Welcome to Student Management System</h1>"
        + "<p style='font-size:16px;'>"
        + "Here is an overview of your student records."
        + "</p></html>"
    );

    welcome.setFont(new Font("Arial", Font.PLAIN, 19));

    mainPanel.add(welcome, BorderLayout.NORTH);

    // STATISTICS PANEL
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

    // ADD FOUR STATISTIC CARDS
    statistics.add(
        createStatCard(
            "TOTAL STUDENTS",
            String.valueOf(totalStudents),
            new Color(45, 110, 190)
        )
    );

    statistics.add(
        createStatCard(
            "MALE STUDENTS",
            String.valueOf(maleStudents),
            new Color(25, 150, 120)
        )
    );

    statistics.add(
        createStatCard(
            "FEMALE STUDENTS",
            String.valueOf(femaleStudents),
            new Color(180, 90, 160)
        )
    );

    statistics.add(
        createStatCard(
            "TOTAL COURSES",
            String.valueOf(totalCourses),
            new Color(220, 145, 45)
        )
    );

    mainPanel.add(statistics, BorderLayout.CENTER);

    content.add(mainPanel, BorderLayout.CENTER);

    content.revalidate();
    content.repaint();
}

// CREATE STATISTIC CARD
private JPanel createStatCard(
    String title,
    String value,
    Color accent
) {

    JPanel card = new JPanel(new BorderLayout(10, 15));

    card.setBackground(Color.WHITE);

    card.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(
                0, 6, 0, 0, accent
            ),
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
    // CREATE FORM FIELD
    private JTextField createField(
        JPanel panel,
        GridBagConstraints gbc,
        String label,
        int row
    ) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        JLabel fieldLabel = new JLabel(label);

        fieldLabel.setFont(new Font("Arial", Font.BOLD, 17));

        panel.add(fieldLabel, gbc);

        JTextField field = new JTextField(22);

        field.setFont(new Font("Arial", Font.PLAIN, 18));
        field.setPreferredSize(new Dimension(300, 42));

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(field, gbc);

        return field;
    }

    // REGISTER STUDENT
    private void showRegistrationForm() {

        content.removeAll();

        content.add(createHeader("Register Student"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());

        form.setBackground(BACKGROUND);
        form.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField name = createField(form, gbc, "Student Name:", 0);
        JTextField reg = createField(form, gbc, "Registration Number:", 1);
        JTextField course = createField(form, gbc, "Course:", 2);
        JTextField phone = createField(form, gbc, "Phone Number:", 3);
        JTextField year = createField(form, gbc, "Year of Study (1-4):", 4);
        JTextField semester = createField(form, gbc, "Semester:", 5);
        JTextField email = createField(form, gbc, "Email:", 6);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.weightx = 0;

        JLabel genderLabel = new JLabel("Gender:");

        genderLabel.setFont(new Font("Arial", Font.BOLD, 17));

        form.add(genderLabel, gbc);

        JComboBox<String> gender = new JComboBox<>(
            new String[]{"Male", "Female"}
        );

        gender.setFont(new Font("Arial", Font.PLAIN, 17));
        gender.setPreferredSize(new Dimension(300, 42));

        gbc.gridx = 1;
        gbc.weightx = 1;

        form.add(gender, gbc);

        JButton save = new JButton("SAVE STUDENT");

        styleButton(save);

        gbc.gridx = 1;
        gbc.gridy = 8;

        form.add(save, gbc);

        save.addActionListener(e -> {

            try {

                String studentName = name.getText().trim();
                String registration = reg.getText().trim();
                String studentCourse = course.getText().trim();
                String studentPhone = phone.getText().trim();
                String studentYear = year.getText().trim();
                String studentSemester = semester.getText().trim();
                String studentEmail = email.getText().trim();
                String studentGender = gender.getSelectedItem().toString();

                if (studentName.isEmpty() || registration.isEmpty()
                    || studentCourse.isEmpty() || studentPhone.isEmpty()
                    || studentYear.isEmpty() || studentSemester.isEmpty()
                    || studentEmail.isEmpty()) {

                    JOptionPane.showMessageDialog(this,
                        "Please fill in all fields!");

                    return;
                }

                int yearOfStudy = Integer.parseInt(studentYear);

                if (yearOfStudy < 1 || yearOfStudy > 4) {

                    JOptionPane.showMessageDialog(this,
                        "Year of study must be between 1 and 4.");

                    return;
                }

                String sql = "INSERT INTO students "
                    + "(name, registration_number, course, phone, "
                    + "year_of_study, semester, email, gender) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                try (Connection connection = DBConnection.getConnection();
                     PreparedStatement statement = connection.prepareStatement(sql)) {

                    statement.setString(1, studentName);
                    statement.setString(2, registration);
                    statement.setString(3, studentCourse);
                    statement.setString(4, studentPhone);
                    statement.setInt(5, yearOfStudy);
                    statement.setString(6, studentSemester);
                    statement.setString(7, studentEmail);
                    statement.setString(8, studentGender);

                    statement.executeUpdate();

                    JOptionPane.showMessageDialog(this,
                        "Student registered successfully!");

                    showStudents();
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                    "Enter a valid year of study!");

            } catch (SQLException ex) {

                if (ex.getErrorCode() == 1062) {

                    JOptionPane.showMessageDialog(this,
                        "Registration number already exists!");

                } else {

                    showError(ex);
                }
            }
        });

        content.add(new JScrollPane(form), BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }

    // VIEW STUDENTS
    private void showStudents() {

        content.removeAll();

        content.add(createHeader("All Registered Students"), BorderLayout.NORTH);

        String[] columns = {
            "ID", "Name", "Registration Number", "Course",
            "Phone", "Year", "Semester", "Email", "Gender"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);

        table.setRowHeight(42);
        table.setFont(new Font("Arial", Font.PLAIN, 16));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        table.getTableHeader().setPreferredSize(
            new Dimension(0, 45)
        );

        String sql = "SELECT * FROM students";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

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

        JScrollPane scroll = new JScrollPane(table);

        content.add(scroll, BorderLayout.CENTER);

        JButton refresh = new JButton("REFRESH TABLE");

        styleButton(refresh);

        refresh.addActionListener(e -> showStudents());

        JPanel bottom = new JPanel();

        bottom.add(refresh);

        content.add(bottom, BorderLayout.SOUTH);

        content.revalidate();
        content.repaint();
    }

    // SEARCH STUDENT
    private void searchStudent() {

        String[] options = {
            "Student ID",
            "Registration Number"
        };

        int choice = JOptionPane.showOptionDialog(
            this,
            "Choose search method:",
            "Search Student",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice == -1) return;

        String value = JOptionPane.showInputDialog(
            this,
            choice == 0 ? "Enter student ID:" : "Enter registration number:"
        );

        if (value == null || value.trim().isEmpty()) return;

        String sql = choice == 0
            ? "SELECT * FROM students WHERE id = ?"
            : "SELECT * FROM students WHERE registration_number = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (choice == 0) {
                statement.setInt(1, Integer.parseInt(value.trim()));
            } else {
                statement.setString(1, value.trim());
            }

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    String details =
                        "ID: " + result.getInt("id")
                        + "\nName: " + result.getString("name")
                        + "\nRegistration Number: " + result.getString("registration_number")
                        + "\nCourse: " + result.getString("course")
                        + "\nPhone: " + result.getString("phone")
                        + "\nYear: " + result.getInt("year_of_study")
                        + "\nSemester: " + result.getString("semester")
                        + "\nEmail: " + result.getString("email")
                        + "\nGender: " + result.getString("gender");

                    JTextArea area = new JTextArea(details);

                    area.setFont(new Font("Arial", Font.PLAIN, 18));
                    area.setEditable(false);
                    area.setRows(10);
                    area.setColumns(35);

                    JOptionPane.showMessageDialog(this,
                        new JScrollPane(area),
                        "Student Found",
                        JOptionPane.INFORMATION_MESSAGE);

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Student not found!");
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Enter a valid student ID!");

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // UPDATE STUDENT
    private void updateStudent() {

        String idInput = JOptionPane.showInputDialog(
            this, "Enter student ID to update:"
        );

        if (idInput == null || idInput.trim().isEmpty()) return;

        try {

            int id = Integer.parseInt(idInput.trim());

            String selectSql = "SELECT * FROM students WHERE id = ?";

            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement select = connection.prepareStatement(selectSql)) {

                select.setInt(1, id);

                try (ResultSet result = select.executeQuery()) {

                    if (!result.next()) {

                        JOptionPane.showMessageDialog(this,
                            "Student not found!");

                        return;
                    }

                    JTextField name = new JTextField(result.getString("name"));
                    JTextField reg = new JTextField(result.getString("registration_number"));
                    JTextField course = new JTextField(result.getString("course"));
                    JTextField phone = new JTextField(result.getString("phone"));
                    JTextField year = new JTextField(
                        String.valueOf(result.getInt("year_of_study"))
                    );
                    JTextField semester = new JTextField(result.getString("semester"));
                    JTextField email = new JTextField(result.getString("email"));

                    JTextField[] fields = {
                        name, reg, course, phone, year, semester, email
                    };

                    for (JTextField field : fields) {
                        field.setFont(new Font("Arial", Font.PLAIN, 17));
                        field.setPreferredSize(new Dimension(250, 38));
                    }

                    JComboBox<String> gender = new JComboBox<>(
                        new String[]{"Male", "Female"}
                    );

                    gender.setFont(new Font("Arial", Font.PLAIN, 17));
                    gender.setSelectedItem(result.getString("gender"));

                    JPanel panel = new JPanel(new GridLayout(0, 2, 10, 12));

                    String[] labels = {
                        "Name:", "Registration Number:", "Course:",
                        "Phone:", "Year of Study:", "Semester:",
                        "Email:", "Gender:"
                    };

                    for (int i = 0; i < fields.length; i++) {
                        panel.add(new JLabel(labels[i]));
                        panel.add(fields[i]);
                    }

                    panel.add(new JLabel(labels[7]));
                    panel.add(gender);

                    int answer = JOptionPane.showConfirmDialog(
                        this,
                        panel,
                        "Update Student",
                        JOptionPane.OK_CANCEL_OPTION
                    );

                    if (answer != JOptionPane.OK_OPTION) return;

                    int newYear = Integer.parseInt(year.getText().trim());

                    if (newYear < 1 || newYear > 4) {

                        JOptionPane.showMessageDialog(this,
                            "Year must be between 1 and 4.");

                        return;
                    }

                    String updateSql = "UPDATE students SET "
                        + "name=?, registration_number=?, course=?, phone=?, "
                        + "year_of_study=?, semester=?, email=?, gender=? "
                        + "WHERE id=?";

                    try (PreparedStatement update =
                             connection.prepareStatement(updateSql)) {

                        update.setString(1, name.getText().trim());
                        update.setString(2, reg.getText().trim());
                        update.setString(3, course.getText().trim());
                        update.setString(4, phone.getText().trim());
                        update.setInt(5, newYear);
                        update.setString(6, semester.getText().trim());
                        update.setString(7, email.getText().trim());
                        update.setString(8, gender.getSelectedItem().toString());
                        update.setInt(9, id);

                        update.executeUpdate();

                        JOptionPane.showMessageDialog(this,
                            "Student updated successfully!");

                        showStudents();
                    }
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Enter a valid ID and year of study!");

        } catch (SQLException ex) {

            if (ex.getErrorCode() == 1062) {

                JOptionPane.showMessageDialog(this,
                    "Registration number already belongs to another student!");

            } else {

                showError(ex);
            }
        }
    }

    // DELETE STUDENT
    private void deleteStudent() {

        String[] options = {
            "Student ID",
            "Registration Number"
        };

        int choice = JOptionPane.showOptionDialog(
            this,
            "Choose deletion method:",
            "Delete Student",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.WARNING_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice == -1) return;

        String value = JOptionPane.showInputDialog(
            this,
            choice == 0 ? "Enter student ID:" : "Enter registration number:"
        );

        if (value == null || value.trim().isEmpty()) return;

        String sql = choice == 0
            ? "SELECT * FROM students WHERE id = ?"
            : "SELECT * FROM students WHERE registration_number = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (choice == 0) {
                statement.setInt(1, Integer.parseInt(value.trim()));
            } else {
                statement.setString(1, value.trim());
            }

            int studentId;

            try (ResultSet result = statement.executeQuery()) {

                if (!result.next()) {

                    JOptionPane.showMessageDialog(this,
                        "Student not found!");

                    return;
                }

                studentId = result.getInt("id");

                int confirmation = JOptionPane.showConfirmDialog(
                    this,
                    "Delete " + result.getString("name") + " ("
                    + result.getString("registration_number") + ")?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

                if (confirmation != JOptionPane.YES_OPTION) return;
            }

            String deleteSql = "DELETE FROM students WHERE id = ?";

            try (PreparedStatement delete =
                     connection.prepareStatement(deleteSql)) {

                delete.setInt(1, studentId);

                delete.executeUpdate();

                JOptionPane.showMessageDialog(this,
                    "Student deleted successfully!");

                showStudents();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Enter a valid student ID!");

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // BUTTON DESIGN
    private void styleButton(JButton button) {

        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setPreferredSize(new Dimension(210, 50));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ERROR HANDLING
    private void showError(SQLException ex) {

        JOptionPane.showMessageDialog(
            this,
            "Database error: " + ex.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
        );

        ex.printStackTrace();
    }
}
//javac -cp ".:lib/*" StudentManagementSystem.java
//java -cp ".:lib/*" StudentManagementSystem