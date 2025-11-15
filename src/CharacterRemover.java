import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CharacterRemover extends JFrame implements ActionListener {
    JLabel textLabel;
    JCheckBox vowelCheckbox, consonantCheckbox, numberCheckbox;
    JButton removeButton, restoreButton;
    String originalText = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public CharacterRemover() {
        setTitle("Character Remover");
        setLayout(new GridLayout(3, 1)); // 3 rows, 1 column

        // Label (Row 1)
        textLabel = new JLabel(originalText, SwingConstants.CENTER);
        textLabel.setName("textLabel");
        add(textLabel);

        // Panel for checkboxes (Row 2)
        JPanel checkboxPanel = new JPanel(new FlowLayout());
        vowelCheckbox = new JCheckBox("Vowels");
        vowelCheckbox.setName("vowelCheckbox");
        checkboxPanel.add(vowelCheckbox);

        consonantCheckbox = new JCheckBox("Consonants");
        consonantCheckbox.setName("consonantCheckbox");
        checkboxPanel.add(consonantCheckbox);

        numberCheckbox = new JCheckBox("Numbers");
        numberCheckbox.setName("numberCheckbox");
        checkboxPanel.add(numberCheckbox);

        add(checkboxPanel);

        // Panel for buttons (Row 3)
        JPanel buttonPanel = new JPanel(new FlowLayout());
        removeButton = new JButton("Remove");
        removeButton.setName("removeButton");
        removeButton.addActionListener(this);
        buttonPanel.add(removeButton);

        restoreButton = new JButton("Restore");
        restoreButton.setName("restoreButton");
        restoreButton.addActionListener(this);
        buttonPanel.add(restoreButton);

        add(buttonPanel);

        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == removeButton) {
            String text = originalText;

            if (vowelCheckbox.isSelected()) {
                text = text.replaceAll("[AEIOU]", "");
            }
            if (consonantCheckbox.isSelected()) {
                text = text.replaceAll("[BCDFGHJKLMNPQRSTVWXYZ]", "");
            }
            if (numberCheckbox.isSelected()) {
                text = text.replaceAll("[0-9]", "");
            }

            textLabel.setText(text);
        } else if (e.getSource() == restoreButton) {
            textLabel.setText(originalText);
        }
    }

    public static void main(String[] args) {
        new CharacterRemover();
    }
}
