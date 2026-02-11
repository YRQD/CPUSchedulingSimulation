import javax.swing.*;
import java.util.LinkedList;

public class GUI {
    private JPanel panel1,
            mainPanel;
    private JLabel label1,
            label2,
            label3,
            label4;
    private JButton addButton,
            startButton;
    private JTextField nField,
            burstField,
            prioField,
            quantumField;
    private JTextArea textArea;
    private JFrame mainFrame;
    private static LinkedList<Process> processes = new LinkedList<>();

    public GUI() {
        setMainFrame();
        setActions();
    }

    private void setMainFrame() {
        mainFrame = new JFrame();
        mainFrame.setContentPane(panel1);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.pack();
        mainFrame.setVisible(true);
    }

    void setActions() {
        addButton.addActionListener(_ -> {
            processes.add(new Process(Integer.parseInt(nField.getText()), Integer.parseInt(burstField.getText()), Integer.parseInt(prioField.getText())));
            nField.setText("");
            burstField.setText("");
            prioField.setText("");
        });

        startButton.addActionListener(_ -> {
            new Display(Algorithms.FCFS(processes), Algorithms.SJF(processes), Algorithms.PRIO(processes), Algorithms.RR(processes, Integer.parseInt(quantumField.getText())));
        });
    }


}
