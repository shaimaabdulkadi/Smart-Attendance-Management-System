//package forms;
//
//import javax.swing.*;
//import java.awt.*;
//import java.util.Timer;
//import java.util.TimerTask;
//
//public class MessageAlerts extends JDialog {
//
//    public enum MessageType {
//        SUCCESS, ERROR, WARNING
//    }
//
//    private static MessageAlerts instance;
//
//    private MessageAlerts() {
//        setUndecorated(true);
//        setAlwaysOnTop(true);
//        setLayout(new BorderLayout());
//        setSize(320, 90);
//    }
//
//    public static MessageAlerts getInstance() {
//        if (instance == null) {
//            instance = new MessageAlerts();
//        }
//        return instance;
//    }
//
//    public void showMessage(String title, String description, MessageType type) {
//        JPanel panel = new JPanel();
//        panel.setLayout(new BorderLayout());
//        panel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
//        panel.setBackground(getColor(type));
//
//        JLabel titleLabel = new JLabel("  " + title);
//        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
//        titleLabel.setForeground(Color.WHITE);
//
//        JLabel descLabel = new JLabel("  " + description);
//        descLabel.setFont(new Font("Arial", Font.PLAIN, 13));
//        descLabel.setForeground(Color.WHITE);
//
//        panel.add(titleLabel, BorderLayout.NORTH);
//        panel.add(descLabel, BorderLayout.CENTER);
//
//        setContentPane(panel);
//
//        // Start position: off-screen (bottom-right)
//        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
//        int x = screenSize.width - getWidth() - 15;
//        int yStart = screenSize.height;
//        int yEnd = screenSize.height - getHeight() - 40;
//
//        setLocation(x, yStart);
//
//        new Thread(() -> {
//            setVisible(true);
//            for (int y = yStart; y > yEnd; y -= 2) {
//                setLocation(x, y);
//                try {
//                    Thread.sleep(3);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//            }
//
//            // Auto-hide after 3 seconds
//            new Timer().schedule(new TimerTask() {
//                @Override
//                public void run() {
//                    dispose();
//                }
//            }, 3000);
//        }).start();
//    }
//
//    private Color getColor(MessageType type) {
//        return switch (type) {
//            case SUCCESS -> new Color(46, 204, 113); // green
//            case ERROR -> new Color(231, 76, 60);    // red
//            case WARNING -> new Color(241, 196, 15); // yellow
//        };
//    }
//}
