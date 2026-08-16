import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class UetEmailGeneratorGUI extends JFrame {

    private JTextField batchField, deptField, countField;
    private JTable emailTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;
    private List<String> generatedEmailsList;

    // Regex Pattern for UET Taxila exact email format
    private static final String EMAIL_REGEX = "^[0-9]{2}-[A-Z]{2,4}-[0-9]{1,3}@students\\.uettaxila\\.edu\\.pk$";
    private static final Pattern PATTERN = Pattern.compile(EMAIL_REGEX);

    public UetEmailGeneratorGUI() {
        setTitle("UET Taxila - Email Generator & Validator");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        generatedEmailsList = new ArrayList<>();

        // --- Top Input Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Configuration"));

        inputPanel.add(new JLabel(" Batch (e.g., 24):"));
        batchField = new JTextField("24");
        inputPanel.add(batchField);

        inputPanel.add(new JLabel(" Department Code (e.g., SE, CS):"));
        deptField = new JTextField("SE");
        inputPanel.add(deptField);

        inputPanel.add(new JLabel(" Total Students:"));
        countField = new JTextField("75");
        inputPanel.add(countField);

        JButton generateBtn = new JButton("Generate & Validate");
        JButton exportBtn = new JButton("Export to .TXT File");
        
        inputPanel.add(generateBtn);
        inputPanel.add(exportBtn);

        add(inputPanel, BorderLayout.NORTH);

        // --- Center Table Panel ---
        String[] columnNames = {"S.No", "Generated Email", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        emailTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(emailTable);
        add(scrollPane, BorderLayout.CENTER);

        // --- Bottom Status Panel ---
        statusLabel = new JLabel(" Ready", JLabel.LEFT);
        statusLabel.setBorder(BorderFactory.createEtchedBorder());
        add(statusLabel, BorderLayout.SOUTH);

        // --- Action Listeners ---
        generateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateAndValidateEmails();
            }
        });

        exportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exportToFile();
            }
        });
    }

    private void generateAndValidateEmails() {
        tableModel.setRowCount(0);
        generatedEmailsList.clear();

        String batch = batchField.getText().trim();
        String dept = deptField.getText().trim().toUpperCase();
        String countText = countField.getText().trim();

        if (batch.isEmpty() || dept.isEmpty() || countText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all input fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int total = Integer.parseInt(countText);
            int validCount = 0;

            for (int i = 1; i <= total; i++) {
                String formattedIndex = String.format("%02d", i);
                String email = batch + "-" + dept + "-" + formattedIndex + "@students.uettaxila.edu.pk";

                boolean isValid = PATTERN.matcher(email).matches();
                if (isValid) {
                    generatedEmailsList.add(email);
                    validCount++;
                    tableModel.addRow(new Object[]{i, email, "Valid"});
                } else {
                    tableModel.addRow(new Object[]{i, email, "Invalid"});
                }
            }

            statusLabel.setText(" Generated & Validated: " + validCount + " / " + total + " emails.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student count must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void exportToFile() {
        if (generatedEmailsList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No valid emails to export. Generate first!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String fileName = "uet_taxila_emails.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (String email : generatedEmailsList) {
                writer.write(email);
                writer.newLine();
            }
            JOptionPane.showMessageDialog(this, "Emails saved successfully to " + fileName, "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UetEmailGeneratorGUI().setVisible(true);
        });
    }
}