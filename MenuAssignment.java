package menuassignment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MenuAssignment extends JFrame implements ActionListener {

    private JTextArea textArea;

    private JMenuItem dateTimeItem;
    private JMenuItem saveItem;
    private JMenuItem colorItem;
    private JMenuItem exitItem;

    private Color currentGreenColor = null;

    public MenuAssignment() {

        setTitle("Menu Assignment");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // IMPROVEMENT 1:
        // Enable line wrapping for better text readability.
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        dateTimeItem = new JMenuItem("Show Date and Time");
        saveItem = new JMenuItem("Save to Log");
        colorItem = new JMenuItem("Change Background");
        exitItem = new JMenuItem("Exit");

        dateTimeItem.addActionListener(this);
        saveItem.addActionListener(this);
        colorItem.addActionListener(this);
        exitItem.addActionListener(this);

        menu.add(dateTimeItem);
        menu.add(saveItem);
        menu.add(colorItem);
        menu.add(exitItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == dateTimeItem) {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");

            String currentDateTime =
                    LocalDateTime.now().format(formatter);

            textArea.setText(currentDateTime);
        }

        else if (e.getSource() == saveItem) {

            // IMPROVEMENT 2:
            // Automatically close the file using try-with-resources.

            try (FileWriter writer = new FileWriter("log.txt")) {

                writer.write(textArea.getText());

                JOptionPane.showMessageDialog(this,
                        "Text saved successfully to log.txt");

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error saving file: " + ex.getMessage());
            }
        }

        else if (e.getSource() == colorItem) {

            // IMPROVEMENT 3:
            // Generate different shades of green using HSB values.
            // Generate the color only once during each program run.

            if (currentGreenColor == null) {

                Random random = new Random();

                float hue = 0.28f + random.nextFloat() * 0.12f;
                float saturation = 0.35f + random.nextFloat() * 0.35f;
                float brightness = 0.65f + random.nextFloat() * 0.30f;

                currentGreenColor =
                        Color.getHSBColor(hue, saturation, brightness);
            }

            // IMPROVEMENT 4:
            // Apply the green color directly to the text area.
            // This fixes the hidden background color problem.

            textArea.setBackground(currentGreenColor);
            getContentPane().setBackground(currentGreenColor);
        }

        else if (e.getSource() == exitItem) {

            System.exit(0);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new MenuAssignment());
    }
}