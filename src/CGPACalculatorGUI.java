
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class CGPACalculatorGUI extends JFrame implements ActionListener {

    JTextField nameField, idField;
    JTextField courseField, creditField;
    JComboBox<String> semesterBox, gradeBox;

    JButton addCourseBtn, sgpaBtn, cgpaBtn, nextBtn, clearBtn;

    JTextArea resultArea;

    ArrayList<Semester> semesters = new ArrayList<>();

    double semCredits = 0;
    double semPoints = 0;

    // Theme Colors
    Color darkBg = new Color(18, 18, 18);
    Color panelBg = new Color(30, 30, 30);
    Color green = new Color(0, 255, 140);

    public CGPACalculatorGUI() {

        setTitle("CGPA Calculator");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(darkBg);

        // ================= STUDENT PANEL =================

        JPanel studentPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 12));

        studentPanel.setBackground(panelBg);

        studentPanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(green),
                        "Student Info",
                        0,
                        0,
                        new Font("Arial", Font.BOLD, 14),
                        green
                )
        );

        nameField = styleField(new JTextField(15));
        idField = styleField(new JTextField(10));

        studentPanel.add(createLabel("Name:"));
        studentPanel.add(nameField);

        studentPanel.add(createLabel("ID:"));
        studentPanel.add(idField);

        add(studentPanel, BorderLayout.NORTH);

        // ================= COURSE PANEL =================

        JPanel coursePanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 15));

        coursePanel.setBackground(panelBg);

        coursePanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(green),
                        "Add Course",
                        0,
                        0,
                        new Font("Arial", Font.BOLD, 14),
                        green
                )
        );

        courseField = styleField(new JTextField(12));
        creditField = styleField(new JTextField(6));

        String[] semArr = {
                "Semester 1",
                "Semester 2",
                "Semester 3",
                "Semester 4",
                "Semester 5",
                "Semester 6",
                "Semester 7",
                "Semester 8"
        };

        semesterBox = styleCombo(
                new JComboBox<>(semArr)
        );

        String[] gradeArr = {
                "A+",
                "A",
                "A-",
                "B+",
                "B",
                "B-",
                "C+",
                "C",
                "D",
                "F"
        };

        gradeBox = styleCombo(
                new JComboBox<>(gradeArr)
        );

        addCourseBtn = createButton("Add Course");

        coursePanel.add(createLabel("Semester:"));
        coursePanel.add(semesterBox);

        coursePanel.add(createLabel("Course:"));
        coursePanel.add(courseField);

        coursePanel.add(createLabel("Credit:"));
        coursePanel.add(creditField);

        coursePanel.add(createLabel("Grade:"));
        coursePanel.add(gradeBox);

        coursePanel.add(addCourseBtn);

        add(coursePanel, BorderLayout.CENTER);

        // ================= BOTTOM BUTTONS =================

        JPanel btnPanel = new JPanel();

        btnPanel.setBackground(panelBg);

        sgpaBtn = createButton("SGPA");
        cgpaBtn = createButton("CGPA");
        nextBtn = createButton("Next Semester");
        clearBtn = createButton("Clear All");

        btnPanel.add(sgpaBtn);
        btnPanel.add(cgpaBtn);
        btnPanel.add(nextBtn);
        btnPanel.add(clearBtn);

        add(btnPanel, BorderLayout.SOUTH);

        // ================= RESULT AREA =================

        resultArea = new JTextArea(18, 40);

        resultArea.setBackground(Color.BLACK);
        resultArea.setForeground(green);
        resultArea.setCaretColor(green);

        resultArea.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );

        resultArea.setEditable(false);

        resultArea.setMargin(
                new Insets(10, 10, 10, 10)
        );

        JScrollPane scroll =
                new JScrollPane(resultArea);

        scroll.getViewport().setBackground(Color.BLACK);

        add(scroll, BorderLayout.EAST);

        setVisible(true);
    }

    // ================= LABEL =================

    private JLabel createLabel(String text) {

        JLabel lbl = new JLabel(text);

        lbl.setForeground(green);

        lbl.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        return lbl;
    }

    // ================= TEXT FIELD =================

    private JTextField styleField(JTextField tf) {

        tf.setBackground(
                new Color(45, 45, 45)
        );

        tf.setForeground(green);

        tf.setCaretColor(green);

        tf.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        tf.setBorder(
                BorderFactory.createLineBorder(green)
        );

        return tf;
    }

    // ================= COMBO BOX =================

    private JComboBox<String> styleCombo(
            JComboBox<String> box) {

        box.setBackground(
                new Color(45, 45, 45)
        );

        box.setForeground(green);

        box.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        return box;
    }

    // ================= BUTTON =================

    private JButton createButton(String text) {

        JButton btn = new JButton(text);

        btn.setBackground(green);

        btn.setForeground(Color.BLACK);

        btn.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        btn.setFocusPainted(false);

        btn.addActionListener(this);

        return btn;
    }

    // ================= GRADE POINT =================

    private double getGradePoint(String grade) {

        switch (grade) {

            case "A+":
                return 4.00;

            case "A":
                return 3.75;

            case "A-":
                return 3.50;

            case "B+":
                return 3.25;

            case "B":
                return 3.00;

            case "B-":
                return 2.75;

            case "C+":
                return 2.50;

            case "C":
                return 2.25;

            case "D":
                return 2.00;

            case "F":
                return 0.00;

            default:
                return 0.00;
        }
    }

    // ================= ACTION =================

    @Override
    public void actionPerformed(ActionEvent e) {

        // ================= ADD COURSE =================

        if (e.getSource() == addCourseBtn) {

            try {

                String course =
                        courseField.getText().trim();

                String creditText =
                        creditField.getText().trim();

                String grade =
                        (String) gradeBox.getSelectedItem();

                String semester =
                        (String) semesterBox.getSelectedItem();

                if (course.isEmpty()
                        || creditText.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter Course and Credit.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                double credit =
                        Double.parseDouble(creditText);

                if (credit <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Credit must be greater than 0.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                double point =
                        getGradePoint(grade);

                double qualityPoint =
                        credit * point;

                semCredits += credit;
                semPoints += qualityPoint;

                resultArea.append(
                        "Semester: " + semester + "\n"
                        + "Course: " + course + "\n"
                        + "Credit: " + credit + "\n"
                        + "Grade: " + grade + "\n"
                        + "Point: " + point + "\n"
                        + "------------------------------\n"
                );

                courseField.setText("");
                creditField.setText("");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Credit must be a number.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        // ================= SGPA =================

        else if (e.getSource() == sgpaBtn) {

            if (semCredits == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "No course added yet.",
                        "SGPA",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            double sgpa =
                    semPoints / semCredits;

            resultArea.append(
                    "\n========== SGPA ==========\n"
                    + String.format(
                            "Semester Credits : %.2f\n",
                            semCredits
                    )
                    + String.format(
                            "Semester Points  : %.2f\n",
                            semPoints
                    )
                    + String.format(
                            "SGPA             : %.2f\n",
                            sgpa
                    )
                    + "===========================\n\n"
            );
        }

        // ================= NEXT SEMESTER =================

        else if (e.getSource() == nextBtn) {

            if (semCredits == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Add courses before moving to next semester.",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            String semester =
                    (String) semesterBox.getSelectedItem();

            double sgpa =
                    semPoints / semCredits;

            semesters.add(
                    new Semester(
                            semester,
                            semCredits,
                            semPoints,
                            sgpa
                    )
            );

            resultArea.append(
                    "\n***** " + semester
                    + " Completed *****\n"
            );

            resultArea.append(
                    String.format(
                            "SGPA: %.2f\n\n",
                            sgpa
                    )
            );

            semCredits = 0;
            semPoints = 0;

            JOptionPane.showMessageDialog(
                    this,
                    semester + " saved successfully!\n"
                    + "You can now enter the next semester.",
                    "Next Semester",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }

        // ================= CGPA =================

        else if (e.getSource() == cgpaBtn) {

            double totalCredits = 0;
            double totalPoints = 0;

            for (Semester s : semesters) {

                totalCredits += s.credits;
                totalPoints += s.points;
            }

            totalCredits += semCredits;
            totalPoints += semPoints;

            if (totalCredits == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "No course data available.",
                        "CGPA",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            double cgpa =
                    totalPoints / totalCredits;

            resultArea.append(
                    "\n========== CGPA ==========\n"
                    + String.format(
                            "Total Credits : %.2f\n",
                            totalCredits
                    )
                    + String.format(
                            "Total Points  : %.2f\n",
                            totalPoints
                    )
                    + String.format(
                            "CGPA          : %.2f\n",
                            cgpa
                    )
                    + "===========================\n\n"
            );
        }

        // ================= CLEAR ALL =================

        else if (e.getSource() == clearBtn) {

            int choice =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to clear everything?",
                            "Clear All",
                            JOptionPane.YES_NO_OPTION
                    );

            if (choice == JOptionPane.YES_OPTION) {

                nameField.setText("");
                idField.setText("");

                courseField.setText("");
                creditField.setText("");

                semesterBox.setSelectedIndex(0);
                gradeBox.setSelectedIndex(0);

                resultArea.setText("");

                semesters.clear();

                semCredits = 0;
                semPoints = 0;
            }
        }
    }

    // ================= SEMESTER CLASS =================

    static class Semester {

        String name;
        double credits;
        double points;
        double sgpa;

        Semester(
                String name,
                double credits,
                double points,
                double sgpa) {

            this.name = name;
            this.credits = credits;
            this.points = points;
            this.sgpa = sgpa;
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new CGPACalculatorGUI()
        );
    }
}

