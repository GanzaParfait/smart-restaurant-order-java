import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class NotebookWindow extends JFrame {
    private final StorageOperations storage;
    private final JTextField categoryField;
    private final JTextField headingField;
    private final JTextArea descriptionArea;
    private final JTextField additionalInfoField;
    private final JButton saveButton;
    private final JButton displayButton;
    private final JButton clearButton;

    public NotebookWindow(StorageOperations storage) {
        this.storage = storage;

        setTitle("My Personal Notebook");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 5, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 0, 4, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        int row = 0;

        gbc.gridy = row++;
        formPanel.add(new JLabel("Category"), gbc);
        categoryField = new JTextField();
        gbc.gridy = row++;
        formPanel.add(categoryField, gbc);

        gbc.gridy = row++;
        formPanel.add(new JLabel("Heading"), gbc);
        headingField = new JTextField();
        gbc.gridy = row++;
        formPanel.add(headingField, gbc);

        gbc.gridy = row++;
        formPanel.add(new JLabel("Description"), gbc);
        descriptionArea = new JTextArea(5, 30);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        gbc.gridy = row++;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        formPanel.add(descScroll, gbc);

        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = row++;
        formPanel.add(new JLabel("Additional information"), gbc);
        additionalInfoField = new JTextField();
        gbc.gridy = row++;
        formPanel.add(additionalInfoField, gbc);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        saveButton = new JButton("Save");
        displayButton = new JButton("Display Notes");
        clearButton = new JButton("Clear");

        buttonPanel.add(saveButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.SOUTH);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveNote();
            }
        });

        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showNotesDialog();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
    }

    private void saveNote() {
        String category = categoryField.getText().trim();
        String heading = headingField.getText().trim();
        String description = descriptionArea.getText().trim();
        String additionalInfo = additionalInfoField.getText().trim();

        if (category.isEmpty() || heading.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please fill in at least Category, Heading, and Description.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        PersonalNote note = new DetailedNote(category, heading, description, additionalInfo);
        try {
            storage.writeNote(note);
            JOptionPane.showMessageDialog(
                this,
                "Note saved successfully!",
                "Saved",
                JOptionPane.INFORMATION_MESSAGE
            );
            clearFields();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Save Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void showNotesDialog() {
        JDialog dialog = new JDialog(this, "Saved Notes", true);
        dialog.setSize(480, 340);
        dialog.setLocationRelativeTo(this);

        JTextArea notesArea = new JTextArea(storage.loadNotes());
        notesArea.setEditable(false);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        dialog.add(new JScrollPane(notesArea));
        dialog.setVisible(true);
    }

    private void clearFields() {
        categoryField.setText("");
        headingField.setText("");
        descriptionArea.setText("");
        additionalInfoField.setText("");
    }
}