package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//STOPWATCH LOGIC 
class StopWatchLogic {
 private int hours, minutes, seconds;
 private Timer timer;
 private boolean running;

 public StopWatchLogic() {
     hours = minutes = seconds = 0;
     running = false;

     
     timer = new Timer(1000, new ActionListener() {
         public void actionPerformed(ActionEvent e) {
             seconds++;
             if (seconds == 60) {
                 seconds = 0;
                 minutes++;
             }
             if (minutes == 60) {
                 minutes = 0;
                 hours++;
             }
         }
     });
 }

 public void start() {
     timer.start();
     running = true;
 }

 public void stop() {
     timer.stop();
     running = false;
 }

 public void reset() {
     timer.stop();
     hours = minutes = seconds = 0;
     running = false;
 }

 public boolean isRunning() {
     return running;
 }

 public String getTime() {
     String h = (hours < 10 ? "0" : "") + hours;
     String m = (minutes < 10 ? "0" : "") + minutes;
     String s = (seconds < 10 ? "0" : "") + seconds;
     return h + ":" + m + ":" + s;
 }

}
public class StopWatchGUI {

    private JFrame frame;
    private JLabel timeLabel;
    private JButton startStopButton, resetButton, exitButton;
    private StopWatchLogic logic;

    public StopWatchGUI() {
        logic = new StopWatchLogic();

        //  FRAME
        frame = new JFrame("Ayesha's Stopwatch");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        //  BACKGROUND PANEL
        BackgroundPanel bgPanel = new BackgroundPanel("src/gui/background.png");
        bgPanel.setLayout(new BorderLayout(0, 20)); // spacing between top, center, bottom
        frame.setContentPane(bgPanel);

        setupTopPanel(bgPanel);
        setupCenterPanel(bgPanel);
        setupBottomPanel(bgPanel);

        addListeners();

       
        new Timer(100, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timeLabel.setText(logic.getTime());
            }
        }).start();

        frame.setVisible(true);
    }

    //  TOP PANEL
    private void setupTopPanel(JPanel bgPanel) {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("AYESHA'S STOPWATCH", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        exitButton = new JButton("EXIT");
        exitButton.setFocusPainted(false);
        exitButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        exitButton.setBackground(new Color(214, 121, 138));
        exitButton.setForeground(Color.WHITE);
        exitButton.setPreferredSize(new Dimension(70, 35));

        topPanel.add(title, BorderLayout.CENTER);
        topPanel.add(exitButton, BorderLayout.EAST);

        bgPanel.add(topPanel, BorderLayout.NORTH);
    }

    // CENTER PANEL 
    private void setupCenterPanel(JPanel bgPanel) {
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        timeLabel = new JLabel(logic.getTime(), SwingConstants.CENTER);
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 70));
        timeLabel.setForeground(Color.WHITE);

        centerPanel.add(timeLabel);
        bgPanel.add(centerPanel, BorderLayout.CENTER);
    }

    //  BOTTOM PANEL 
    private void setupBottomPanel(JPanel bgPanel) {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));

        startStopButton = createStyledButton("START");
        resetButton = createStyledButton("RESET");

        bottomPanel.add(startStopButton);
        bottomPanel.add(resetButton);

        bgPanel.add(bottomPanel, BorderLayout.SOUTH);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 20));
        button.setBackground(new Color(214, 121, 138));
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(140, 50));
        return button;
    }

    private void addListeners() {
        // Start/Stop button
        startStopButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!logic.isRunning()) {
                    logic.start();
                    startStopButton.setText("STOP");
                } else {
                    logic.stop();
                    startStopButton.setText("START");
                }
            }
        });

        // Reset button
        resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logic.reset();
                startStopButton.setText("START");
            }
        });

        // Exit button
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    //  BACKGROUND PANEL 
    static class BackgroundPanel extends JPanel {
        private Image bgImage;

        public BackgroundPanel(String filePath) {
            bgImage = new ImageIcon(filePath).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    // MAIN METHOD 
    public static void main(String[] args) {
        new StopWatchGUI(); 
    }
}


