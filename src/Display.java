import javax.swing.*;

public class Display {
    private JPanel mainPanel;
    private JTextArea PRIOArea,
            FCFSArea,
            RRArea,
            SJFArea;
    private JFrame mainFrame;

    public Display(StringBuilder FCFS, StringBuilder SJF, StringBuilder PRIO, StringBuilder RR) {
        setMainFrame();
        FCFSArea.setText("FCFS\n" + FCFS.toString());
        SJFArea.setText("SJF\n" + SJF.toString());
        PRIOArea.setText("PRIO\n" + PRIO.toString());
        RRArea.setText("RR\n" + RR.toString());
    }

    private void setMainFrame() {
        mainFrame = new JFrame();
        mainFrame.setContentPane(mainPanel);
        mainFrame.setSize(900,900);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }
}
