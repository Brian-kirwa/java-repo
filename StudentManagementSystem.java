import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementSystem extends JFrame {

    private JPanel content;
    private JTable table;

    private final Color DARK = new Color(25, 35, 55);
    private final Color BLUE = new Color(45, 110, 190);
    private final Color BACKGROUND = new Color(245, 247, 250);

    public StudentManagementSystem() {

        setTitle("Student Management System");
        setSize(1150, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createSidebar();
        content = new JPanel(new BorderLayout());
        content.setBackground(BACKGROUND);

        add(content, BorderLayout.CENTER);

        showDashboard();
    }

    // START APPLICATION
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new StudentManagementSystem().setVisible(true);
        });
    }

    // SIDEBAR
    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(240, 750));
        sidebar.setBackground(DARK);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("STUDENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 21));
        title.setBorder(BorderFactory.createEmptyBorder(30, 20, 40, 10));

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

            button.setMaximumSize(new Dimension(220, 45));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setBackground(new Color(40, 55, 80));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.PLAIN, 15));
            button.setFocusPainted(false);
            button.setBorderPainted(false);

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
            sidebar.add(Box.createVerticalStrut(12));
        }

        add(sidebar, BorderLayout.WEST);
    }

    // HEADER
    private JPanel createHeader(String heading) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel(heading);
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(DARK);

        JLabel subtitle = new JLabel("Student Management System");
        subtitle.setForeground(Color.GRAY);

        panel.add(title, BorderLayout.WEST);
        panel.add(subtitle, BorderLayout.EAST);

        return panel;
    }

    // DASHBOARD
    private void showDashboard() {

        content.removeAll();

        content.add(createHeader("Dashboard"), BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(BACKGROUND);

        JLabel welcome = new JLabel(
            "<html><center>"
            + "<h1>Welcome!</h1>"
            + "<h3>Student Management System</h3>"
            + "<p>Manage student records efficiently.</p>"
            + "</center></html>"
        );

        welcome.setFont(new Font("Arial", Font.PLAIN, 20));

        center.add(welcome);

        content.add(center, BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }

    // FORM FIELD
    private JTextField createField(JPanel panel, GridBagConstraints gbc,
                                   String label, int row) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        panel.add(new JLabel(label), gbc);

        JTextField field = new JTextField(22);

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

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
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

        form.add(new JLabel("Gender:"), gbc);

        JComboBox<String> gender = new JComboBox<>(
            new String[]{"Male", "Female"}
        );

        gbc.gridx = 1;
        gbc.weightx = 1;

        form.add(gender, gbc);

        JButton save = new JButton("Save Student");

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

        content.add(form, BorderLayout.CENTER);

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

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 12));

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

        JButton refresh = new JButton("Refresh Table");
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

                    JOptionPane.showMessageDialog(this,
                        details, "Student Found",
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

                    JComboBox<String> gender = new JComboBox<>(
                        new String[]{"Male", "Female"}
                    );

                    gender.setSelectedItem(result.getString("gender"));

                    JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));

                    panel.add(new JLabel("Name:"));
                    panel.add(name);

                    panel.add(new JLabel("Registration Number:"));
                    panel.add(reg);

                    panel.add(new JLabel("Course:"));
                    panel.add(course);

                    panel.add(new JLabel("Phone:"));
                    panel.add(phone);

                    panel.add(new JLabel("Year of Study:"));
                    panel.add(year);

                    panel.add(new JLabel("Semester:"));
                    panel.add(semester);

                    panel.add(new JLabel("Email:"));
                    panel.add(email);

                    panel.add(new JLabel("Gender:"));
                    panel.add(gender);

                    int answer = JOptionPane.showConfirmDialog(
                        this, panel, "Update Student",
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
        button.setFont(new Font("Arial", Font.BOLD, 14));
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