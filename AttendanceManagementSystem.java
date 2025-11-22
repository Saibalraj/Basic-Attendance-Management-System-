import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class AttendanceManagementSystem extends JFrame implements ActionListener {

    private String[] students;
    private String[] attendanceStatus;

    private JList<String> studentList;
    private JButton presentButton, absentButton, allPresentButton, allAbsentButton, saveButton;
    private JTextArea attendanceDisplay;
    private JLabel dateLabel;

    public AttendanceManagementSystem(String[] students) {

        this.students = students;
        this.attendanceStatus = new String[students.length];

        for (int i = 0; i < attendanceStatus.length; i++) {
            attendanceStatus[i] = "Absent";
        }

        setTitle("Attendance Management System");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // TOP DATE LABEL
        String today = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
        dateLabel = new JLabel("Date: " + today, SwingConstants.CENTER);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(dateLabel, BorderLayout.NORTH);

        // LEFT STUDENT LIST
        studentList = new JList<>(students);
        studentList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listPane = new JScrollPane(studentList);
        listPane.setPreferredSize(new Dimension(200, 400));
        add(listPane, BorderLayout.WEST);

        // CENTER TEXT AREA
        attendanceDisplay = new JTextArea();
        attendanceDisplay.setEditable(false);
        JScrollPane displayPane = new JScrollPane(attendanceDisplay);
        add(displayPane, BorderLayout.CENTER);

        // BOTTOM BUTTON PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout());

        presentButton = new JButton("Mark Present");
        absentButton = new JButton("Mark Absent");
        allPresentButton = new JButton("Mark All Present");
        allAbsentButton = new JButton("Mark All Absent");
        saveButton = new JButton("Save Attendance");

        buttonPanel.add(presentButton);
        buttonPanel.add(absentButton);
        buttonPanel.add(allPresentButton);
        buttonPanel.add(allAbsentButton);
        buttonPanel.add(saveButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Listeners
        presentButton.addActionListener(this);
        absentButton.addActionListener(this);
        allPresentButton.addActionListener(this);
        allAbsentButton.addActionListener(this);
        saveButton.addActionListener(this);

        updateAttendanceDisplay();
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        // Mark Present
        if (e.getSource() == presentButton) {
            int idx = studentList.getSelectedIndex();
            if (idx != -1) attendanceStatus[idx] = "Present";
            else msg("Select a student first!");
        }

        // Mark Absent
        else if (e.getSource() == absentButton) {
            int idx = studentList.getSelectedIndex();
            if (idx != -1) attendanceStatus[idx] = "Absent";
            else msg("Select a student first!");
        }

        // Mark All Present
        else if (e.getSource() == allPresentButton) {
            for (int i = 0; i < attendanceStatus.length; i++) attendanceStatus[i] = "Present";
        }

        // Mark All Absent
        else if (e.getSource() == allAbsentButton) {
            for (int i = 0; i < attendanceStatus.length; i++) attendanceStatus[i] = "Absent";
        }

        // Save to file
        else if (e.getSource() == saveButton) {
            saveToFile();
        }

        updateAttendanceDisplay();
    }


    // Update UI
    private void updateAttendanceDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append("Attendance Status:\n\n");
        for (int i = 0; i < students.length; i++) {
            sb.append(students[i]).append(" - ").append(attendanceStatus[i]).append("\n");
        }
        attendanceDisplay.setText(sb.toString());
    }

    // Save Attendance to file
    private void saveToFile() {
        try {
            String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
            FileWriter fw = new FileWriter("Attendance_" + date + ".txt");

            fw.write("Attendance Report - " + date + "\n\n");

            for (int i = 0; i < students.length; i++) {
                fw.write(students[i] + " : " + attendanceStatus[i] + "\n");
            }

            fw.close();
            msg("Attendance saved successfully!");

        } catch (Exception e) {
            msg("Error saving file!");
        }
    }

    private void msg(String text) {
        JOptionPane.showMessageDialog(this, text);
    }

    // MAIN FUNCTION
    public static void main(String[] args) {

        int n;
        try {
            n = Integer.parseInt(JOptionPane.showInputDialog("Enter number of students:"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid number!");
            return;
        }

        String[] userStudents = new String[n];

        for (int i = 0; i < n; i++) {
            userStudents[i] = JOptionPane.showInputDialog("Enter student name " + (i + 1) + ":");
            if (userStudents[i] == null || userStudents[i].trim().isEmpty()) {
                userStudents[i] = "Student_" + (i + 1);
            }
        }

        new AttendanceManagementSystem(userStudents);
    }
}
