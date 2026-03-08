import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.io.*;

public class Notepad {

    static JLabel status;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Блокнот");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextPane textPane = new JTextPane();
        JScrollPane scroll = new JScrollPane(textPane);
        frame.add(scroll, BorderLayout.CENTER);

        // Статус бар
        status = new JLabel("Строк: 0 | Слов: 0");
        frame.add(status, BorderLayout.SOUTH);

        // Панель инструментов
        JToolBar toolBar = new JToolBar();

        JButton bold = new JButton("Ж");
        JButton italic = new JButton("К");

        toolBar.add(bold);
        toolBar.add(italic);

        frame.add(toolBar, BorderLayout.NORTH);

        // Меню
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");

        JMenuItem open = new JMenuItem("Открыть");
        JMenuItem save = new JMenuItem("Сохранить");
        JMenuItem exit = new JMenuItem("Выход");

        fileMenu.add(open);
        fileMenu.add(save);
        fileMenu.addSeparator();
        fileMenu.add(exit);

        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);

        JFileChooser chooser = new JFileChooser();

        // Открыть
        open.addActionListener(e -> {
            if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                try {
                    BufferedReader reader = new BufferedReader(new FileReader(file));
                    textPane.read(reader, null);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Ошибка открытия");
                }
            }
        });

        // Сохранить
        save.addActionListener(e -> {
            if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                try {
                    BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                    textPane.write(writer);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Ошибка сохранения");
                }
            }
        });

        exit.addActionListener(e -> System.exit(0));

        // Жирный
        bold.addActionListener(e -> {
            StyledDocument doc = textPane.getStyledDocument();
            int start = textPane.getSelectionStart();
            int end = textPane.getSelectionEnd();

            Style style = textPane.addStyle("Bold", null);
            StyleConstants.setBold(style, true);

            doc.setCharacterAttributes(start, end - start, style, false);
        });

        // Курсив
        italic.addActionListener(e -> {
            StyledDocument doc = textPane.getStyledDocument();
            int start = textPane.getSelectionStart();
            int end = textPane.getSelectionEnd();

            Style style = textPane.addStyle("Italic", null);
            StyleConstants.setItalic(style, true);

            doc.setCharacterAttributes(start, end - start, style, false);
        });

        // Подсчёт слов и строк
        textPane.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { update(textPane); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { update(textPane); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { update(textPane); }
        });

        frame.setVisible(true);
    }

    static void update(JTextPane textPane) {
        String text = textPane.getText();

        int lines = text.split("\n").length;
        int words = text.trim().isEmpty() ? 0 : text.trim().split("\\s+").length;

        status.setText("Строк: " + lines + " | Слов: " + words);
    }
}