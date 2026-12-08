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

        textArea = new JTextArea();
        add(new JScrollPane(textArea), BorderLayout.CENTER);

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

            try {
                FileWriter writer = new FileWriter("log.txt");

                writer.write(textArea.getText());

                writer.close();

                JOptionPane.showMessageDialog(this,
                        "Text saved to log.txt");

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error saving file");
            }
        }

        else if (e.getSource() == colorItem) {

            if (currentGreenColor == null) {

                Random random = new Random();

                int greenValue = 100 + random.nextInt(156);

                currentGreenColor =
                        new Color(0, greenValue, 0);
            }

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