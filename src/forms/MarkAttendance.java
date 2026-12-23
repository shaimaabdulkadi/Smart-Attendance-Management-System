package forms;

import Email.EmailSender;

import com.sun.speech.freetts.Voice;
import com.sun.speech.freetts.VoiceManager;

import com.formdev.flatlaf.FlatIntelliJLaf;
import java.awt.Color;
//import com.formdev.flatlaf.themes.FlatMacLightLaf;
import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;
import java.sql.Connection;
import dao.ConnectionProvider;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.HeadlessException;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import javax.swing.BorderFactory;
import javax.swing.Timer;
import javax.swing.UIManager;
import utility.BDUtility;
import java.sql.Statement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
//import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.time.Duration;
import java.sql.PreparedStatement;
import javax.swing.JDialog;
//import javax.swing.SwingUtilities;
import java.time.LocalTime;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

public class MarkAttendance extends javax.swing.JFrame implements Runnable, ThreadFactory {

    private WebcamPanel panel = null;
    private Webcam webcam = null;
    private ExecutorService executor = Executors.newSingleThreadExecutor(this);
    private volatile boolean running = true;

    public MarkAttendance() {
        initComponents();
        this.getRootPane().setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.BLACK));
        initWebcam();

        Timer timer = new Timer(1, e -> UpdateTime());
        timer.start();
    }

    private void UpdateTime() {
        SimpleDateFormat simple = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

        lbltime.setText(simple.format(new Date()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnexsit1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        webCamPanel = new javax.swing.JPanel();
        lblimage = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lbltime = new javax.swing.JLabel();
        lblcheckinandout = new javax.swing.JLabel();
        lblname = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(52, 152, 219));
        jPanel1.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                jPanel1ComponentShown(evt);
            }
        });

        btnexsit1.setBackground(new java.awt.Color(0, 0, 0));
        btnexsit1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnexsit1.setForeground(new java.awt.Color(255, 255, 255));
        btnexsit1.setText("X");
        btnexsit1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnexsit1ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Mark Attendance");

        jLabel1.setText("📅   📝  🗓  📝");

        jButton1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jButton1.setText("Backup Data");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 181, Short.MAX_VALUE)
                .addComponent(btnexsit1)
                .addGap(164, 164, 164))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(btnexsit1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        webCamPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        webCamPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblimage.setBorder(new javax.swing.border.MatteBorder(null));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Date");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Time");

        lbltime.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbltime.setText("Time");

        lblcheckinandout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        lblname.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(webCamPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(227, 227, 227)
                        .addComponent(jLabel3)
                        .addGap(42, 42, 42)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(206, 206, 206)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbltime, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblname, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblcheckinandout, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(lblimage, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(lbltime, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblimage, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(webCamPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(40, 40, 40)
                .addComponent(lblcheckinandout, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblname, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(111, 111, 111))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnexsit1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexsit1ActionPerformed
        running = false;
        stopWebcam();
        this.hide();

        if (executor != null && !executor.isShutdown()) {
            executor.shutdown();
        }
    }//GEN-LAST:event_btnexsit1ActionPerformed

    private void jPanel1ComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jPanel1ComponentShown
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel1ComponentShown

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        try {
            File backupFolder = new File("backup");
            if (!backupFolder.exists()) {
                backupFolder.mkdirs();
            }

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File file = new File(backupFolder, "attendance_backup_" + timestamp + ".xlsx");

            ExcelWriter.writeFullBackup(file.getAbsolutePath());

            JOptionPane.showMessageDialog(this, "Backup created at:\n" + file.getAbsolutePath(), "Backup Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to backup data!", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatIntelliJLaf());
            //FlatMacLightLaf.setup();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MarkAttendance().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnexsit1;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblcheckinandout;
    private javax.swing.JLabel lblimage;
    private javax.swing.JLabel lblname;
    private javax.swing.JLabel lbltime;
    private javax.swing.JPanel webCamPanel;
    // End of variables declaration//GEN-END:variables

    Map<String, String> resultMap = new HashMap<String, String>();

    long lastScanTime = 0;

    @Override
    public void run() {
        do {
            try {
//            Thread.sleep(1000); // wait a bit
//            JOptionPane.showMessageDialog(null, "wait a bit");
                Result rs = null;
                BufferedImage img = null;

                if (webcam.isOpen()) {
                    img = webcam.getImage();
                    if (img == null) {
                        continue;
                    }
                }

                // Try to scan QR
                LuminanceSource source = new BufferedImageLuminanceSource(img);
                BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

                try {
                    rs = new MultiFormatReader().decode(bitmap);
                } catch (NotFoundException e) {
                    continue; // no QR found yet
                }

                if (rs != null) {
                    // speakAfterQRScan();
                    // ✅ QR found
                    String jsonString = rs.getText();
                    Gson gson = new Gson();
                    java.lang.reflect.Type type = new TypeToken<Map<String, String>>() {
                    }.getType();
                    resultMap = gson.fromJson(jsonString, type);
                    enrichResultMapWithDatabaseDetails();

                    System.out.println("📦 QR Code contains:");
                    for (Map.Entry<String, String> entry : resultMap.entrySet()) {
                        System.out.println(entry.getKey() + ": " + entry.getValue());
                    }

                    sendEmailAfterQR(resultMap.get("email"), resultMap.get("name"));

                    String imagePath = BDUtility.getPath("images\\" + resultMap.get("email") + ".jpg");
                    CircularImageFrame(imagePath);

                    // ✅ Perform face match safely in another thread
//                    BufferedImage capturedFace = img; // use current webcam image
//                    SwingUtilities.invokeLater(() -> {
//                        boolean matched = FaceMatcher.match(
//                                imagePath,
//                                capturedFace,
//                                "resources/haarcascade_frontalface_default.xml",
//                                2000
//                        );
//    if (matched) {
//        String studentName = resultMap.get("name");
//        speakAfterMark(studentName + ", your attendance is successfully marked.");
////        showPopUpForCertainDuration("Face matched ✅", "Success", JOptionPane.INFORMATION_MESSAGE);
////    } else {
////        showPopUpForCertainDuration("Face does not match ❌", "Error", JOptionPane.ERROR_MESSAGE);
//  }
                    // });
                    // ✅ Optional: break loop after detection to avoid scanning again
                    // running = false;
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }

        } while (running);
    }

    private void sendEmailAfterQR(String email, String name) {
        try {
            String phpUrl = "http://localhost/sendEmail.php";
            phpUrl += "?email=" + URLEncoder.encode(email, "UTF-8");
            phpUrl += "&name=" + URLEncoder.encode(name, "UTF-8");

            URL url = new URL(phpUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            System.out.println("📩 PHP Response: " + response.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void speakAfterQRScan() {
        try {
            // ✅ Add this line
            System.setProperty("freetts.voices",
                    "com.sun.speech.freetts.en.us.cmu_us_kal.KevinVoiceDirectory");

            Voice voice = VoiceManager.getInstance().getVoice("kevin16");

            if (voice != null) {
                voice.allocate();
                voice.speak("QR code marked successfully thanks.");
                voice.deallocate();
            } else {
                System.out.println("❌ Voice not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//private void speakAfterMark(String message) {
//    try {
//        System.setProperty("freetts.voices",
//            "com.sun.speech.freetts.en.us.cmu_us_kal.KevinVoiceDirectory");
//
//        Voice voice = VoiceManager.getInstance().getVoice("kevin16");
//
//        if (voice != null) {
//            voice.allocate();
//            voice.speak(message);
//            voice.deallocate();
//        } else {
//            System.out.println("❌ Voice not found.");
//        }
//    } catch (Exception e) {
//        e.printStackTrace();
//    }
//}

    @Override
    public Thread newThread(Runnable r) {
        Thread t = new Thread(r, "My Thread");
        t.setDaemon(true);
        return t;
    }

    private void stopWebcam() {
        if (webcam != null && webcam.isOpen()) {
            webcam.close();

        }
    }

    private void initWebcam() {
        webcam = Webcam.getDefault();
        if (webcam != null) {
            Dimension[] resolutions = webcam.getViewSizes();
            Dimension MaxResolution = resolutions[resolutions.length - 1];

            if (webcam.isOpen()) {
                webcam.close();
            }
            webcam.setCustomViewSizes(MaxResolution);
            webcam.open();

            panel = new WebcamPanel(webcam);
            panel.setPreferredSize(MaxResolution);
            panel.setFPSDisplayed(true);

            webCamPanel.add(panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 689, 518));
            executor.execute(this);

            executor.shutdown();
        } else {
            System.out.println("Somthing wrong the WebCam,try again!");
        }
    }
    private BufferedImage imagee = null;

    private void CircularImageFrame(String imagePath) {
        try {
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from userdetails where email='" + resultMap.get("email") + "';");

            if (!rs.next()) {
                showPopUpForCertainDuration("Student is not registered or deleted", "Invalid QR code", JOptionPane.ERROR_MESSAGE);
                return;
            }

            File imageFile = new File(imagePath);
            System.out.println("Looking for image: " + imageFile.getAbsolutePath());

            if (imageFile.exists()) {
                imagee = ImageIO.read(imageFile);
                imagee = createCircularImage(imagee);
                lblimage.setIcon(new ImageIcon(imagee));
            } else {
                System.out.println("Image not found, displaying initial instead.");
                BufferedImage fallback = new BufferedImage(300, 300, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2 = fallback.createGraphics();

                g2.setColor(Color.BLACK);
                g2.fillOval(25, 25, 250, 250);

                g2.setFont(new Font("Arial", Font.BOLD, 250));
                g2.setColor(Color.WHITE);
                g2.drawString(String.valueOf(resultMap.get("name").charAt(0)).toUpperCase(), 75, 225);
                g2.dispose();

                lblimage.setIcon(new ImageIcon(fallback));
            }

            lblname.setHorizontalAlignment(JLabel.CENTER);
            lblname.setText(resultMap.get("name"));

            if (!checkInCheckOut()) {
                return;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void showPopUpForCertainDuration(String PopUpMessage, String PopUpHeader, Integer iconId) throws HeadlessException {
        final JOptionPane optionPane = new JOptionPane(PopUpMessage, iconId);
        final JDialog dialog = optionPane.createDialog(PopUpHeader);
        Timer timer = new Timer(5000, new ActionListener() {
            //@override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
                clearUserDetails();
            }

        });
        timer.setRepeats(false);
        timer.start();
        dialog.setVisible(true);
    }

    private void clearUserDetails() {
        lblcheckinandout.setText("");
        lblcheckinandout.setBackground(null);
        lblcheckinandout.setForeground(null);
        lblcheckinandout.setOpaque(false);
        lblcheckinandout.setText("");
        lblcheckinandout.setIcon(null);
    }

//    public JPanel createSmartPortal(String name, String department, String photoPath) {
//        JPanel portalCard = new JPanel();
//        portalCard.setLayout(new BoxLayout(portalCard, BoxLayout.Y_AXIS));
//        portalCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
//
//        // All the rest of the setup (profile, quote, mood, etc.)
//        return portalCard;
//    }
//private BufferedImage imagee = null;
    private BufferedImage createCircularImage(BufferedImage image) {
        int targetSize = 280; // make the circle smaller (you can change this to 150, 180 etc.)

        // Scale the image to a square of targetSize
        BufferedImage scaled = new BufferedImage(targetSize, targetSize, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = scaled.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(image, 0, 0, targetSize, targetSize, null);
        g2.dispose();

        // Apply circular mask
        BufferedImage circular = new BufferedImage(targetSize, targetSize, BufferedImage.TYPE_INT_ARGB);
        g2 = circular.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setClip(new Ellipse2D.Float(0, 0, targetSize, targetSize));
        g2.drawImage(scaled, 0, 0, null);
        g2.dispose();

        return circular;
    }

//    private void speakSuccessMessage() {
//        Voice voice;
//        VoiceManager vm = VoiceManager.getInstance();
//        voice = vm.getVoice("kevin16");
//
//        if (voice != null) {
//            voice.allocate();
//            voice.speak("You have checked in successfully");
//            voice.deallocate();
//        } else {
//            System.out.println("Voice not found.");
//        }
//    }
    private boolean checkInCheckOut() throws HeadlessException, SQLException {
        String PopUpHeader = null;
        String PopUpMessage = null;
        Color color = null;

        Connection con = ConnectionProvider.getCon();
        Statement st = con.createStatement();

        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String studentId = resultMap.get("id");

        ResultSet rs = st.executeQuery(
                "SELECT * FROM studentattendance WHERE date = '" + currentDate.format(dateFormatter)
                + "' AND studentid = " + Integer.parseInt(studentId));

        if (rs.next()) {
            // Student already checked in today
            String checkInTimeStr = rs.getString("checkin_time");
            LocalDateTime checkInTime = LocalDateTime.parse(checkInTimeStr, dateTimeFormatter);
            Duration duration = Duration.between(checkInTime, currentDateTime);

            long minutes = duration.toMinutes();
            long seconds = duration.getSeconds() % 60;

            if (minutes < 1) {
                String studentName = resultMap.get("name");
                speakAfterMark(studentName + ", you scanned too soon. Please wait a minute.");

                PopUpHeader = "Check-in Too Soon";
                PopUpMessage = String.format("You need to wait at least 1 minute to check in again.\nTime passed: %d minutes, %d seconds", minutes, seconds);
                showPopUpForCertainDuration(PopUpMessage, PopUpHeader, JOptionPane.WARNING_MESSAGE);
                return false;

            } else {
                PopUpHeader = "Already Checked In";
                PopUpMessage = "You have already checked in today.";

                String studentName = resultMap.get("name");
                speakAfterMark(studentName + ", you have already checked in today.");

                showPopUpForCertainDuration(PopUpMessage, PopUpHeader, JOptionPane.INFORMATION_MESSAGE);

                return false;
            }

        } else {
            // First time check-in for today

            LocalTime currentTime = currentDateTime.toLocalTime();

            LocalTime morningStart = LocalTime.of(7, 0);
            LocalTime morningEnd = LocalTime.of(8, 30);

            LocalTime afternoonStart = LocalTime.of(16, 0);
            LocalTime afternoonEnd = LocalTime.of(16, 40);

            boolean isOnTime = (!currentTime.isBefore(morningStart) && !currentTime.isAfter(morningEnd))
                    || (!currentTime.isBefore(afternoonStart) && !currentTime.isAfter(afternoonEnd));

            String studentName = resultMap.get("name");

// Determine status and messages based on time
            String status;
            String speakMessage;
            
            
            //this line makes absent or present
            
                //isOnTime = true;  // Force always present for demo
                isOnTime = true;
               
                
                
            if (isOnTime) {
                status = "Present";
                speakMessage = studentName + ", your attendance has been successfully marked.";
                PopUpHeader = "Checked In";
                PopUpMessage = "You have successfully checked in at " + currentDateTime.format(dateTimeFormatter);
                color = Color.GREEN;
            } else {
                status = "Absent";
                // studentName should already be defined earlier, so no need to redeclare
                speakMessage = studentName + ", your attendance has been marked absent.";
                PopUpHeader = "Attendance Closed";
                PopUpMessage = "You are late! Attendance has been marked absent.\nCurrent time: " + currentTime;
                color = Color.RED;
            }

// Insert into DB with the correct status
            String insertQuery = "INSERT INTO studentattendance (studentid, date, checkin_time, status) VALUES (?, ?, ?, ?)";
            PreparedStatement pre = con.prepareStatement(insertQuery);
            pre.setInt(1, Integer.parseInt(studentId));
            pre.setString(2, currentDate.format(dateFormatter));
            pre.setString(3, currentDateTime.format(dateTimeFormatter));
            pre.setString(4, status);
            pre.executeUpdate();

// Speak the message
            new Thread(() -> speakAfterMark(speakMessage)).start();

// Optional: slower tasks
            String studentDept = resultMap.get("department");
            String recipientEmail = resultMap.get("email");
            String subject = "Attendance Notification";
            String body = "Hello " + studentName + ",\n\nYour attendance for today has been marked as " + status
                    + ".\nDepartment: " + studentDept + "\nTime: " + currentDateTime.format(dateTimeFormatter);

           ExcelWriter.writeToExcel(studentName, studentDept);

// Send email in background so UI does not wait
new Thread(() -> {
    EmailSender.sendEmail(recipientEmail, subject, body);
}).start();


//            JPanel smartPortal = createSmartPortal(
//                    studentName,
//                    studentDept,
//                    resultMap.get("photoPath") // or whatever your image key is
//            );
// Display the portal in your main panel
            // getContentPane().removeAll();
            // getContentPane().add(smartPortal);
            //getContentPane().revalidate();
            //getContentPane().repaint();
        }

        lblcheckinandout.setHorizontalAlignment(JLabel.CENTER);
        lblcheckinandout.setText(PopUpHeader);
        lblcheckinandout.setForeground(color);
        lblcheckinandout.setBackground(Color.DARK_GRAY);
        lblcheckinandout.setOpaque(true);

        showPopUpForCertainDuration(PopUpMessage, PopUpHeader, JOptionPane.INFORMATION_MESSAGE);
        return true;

    }

    private void enrichResultMapWithDatabaseDetails() {
        try {
            Connection con = ConnectionProvider.getCon();
            String query = "SELECT name, email, department FROM userdetails WHERE email = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, resultMap.get("email"));
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                resultMap.put("name", rs.getString("name")); // update to DB name
                resultMap.put("department", rs.getString("department"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void speakAfterMark(String message) {
        try {
            System.setProperty("freetts.voices",
                    "com.sun.speech.freetts.en.us.cmu_us_kal.KevinVoiceDirectory");

            Voice voice = VoiceManager.getInstance().getVoice("kevin16");

            if (voice != null) {
                voice.allocate();
                voice.speak(message);
                voice.deallocate();
            } else {
                System.out.println("❌ Voice not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void paint(Graphics g) {
        super.paint(g);
        if (imagee != null) {
            g.drawImage(imagee, 0, 0, null);

        }
    }

}
