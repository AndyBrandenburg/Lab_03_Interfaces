import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class ShortLister extends JFrame {
    JPanel main = new JPanel();
    JPanel controlPnl = new JPanel();
    JPanel scrollPnl = new JPanel();
    JLabel titleLbl = new JLabel("ShortLister Demo");

    JTextArea displayArea = new JTextArea(25, 25);
    JButton quitBtn = new JButton("Quit");
    JButton chooserButton = new JButton("Choose File");
    JScrollPane scroller = new JScrollPane(displayArea);
    JFileChooser chooser = new JFileChooser();


    public ShortLister() {
        setTitle("ShortLister Demo");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createGUI();
        enableButtons();

        setVisible(true);
    }

    public static void main(String[] args) {
        ShortLister lister = new ShortLister();
    }

    private void createGUI() {
        main.setLayout(new BorderLayout());
        controlPnl.setLayout(new GridLayout(1, 2));

        controlPnl.add(chooserButton);
        controlPnl.add(quitBtn);
        titleLbl.setFont(new Font("Serif", Font.PLAIN, 24));

        scrollPnl.add(scroller);


        // Add the components to main using BorderLayout
        main.add(BorderLayout.NORTH, titleLbl);
        main.add(BorderLayout.CENTER, scrollPnl);
        main.add(BorderLayout.SOUTH, controlPnl);
        add(main);


    }

    private void enableButtons() {
        chooserButton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
                return;
            }
            File file = chooser.getSelectedFile();
            Filter filter = new ShortWordFilter();

            try (Scanner scanner = new Scanner(file)) {
                while (scanner.hasNext()) {
                    String word = scanner.next();
                    if (filter.accept(word)) {
                        displayArea.append(word + "\n");
                    }
                }
            } catch (Exception ex) {
                displayArea.append("Error reading file.\n");
            }

            quitBtn.addActionListener
                    (
                            (ActionEvent ae) -> System.exit(0)
                    );
        });
    }
}