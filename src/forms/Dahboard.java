
package forms;

//import com.formdev.flatlaf.FlatIntelliJLaf;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.UIManager;
import utility.BDUtility;
//import com.formdev.flatlaf.IntelliJTheme;
import rojerusan.RSTableMetro;
import javax.swing.*;
import com.formdev.flatlaf.FlatIntelliJLaf;
import dao.ConnectionProvider;
import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.io.File;
import java.sql.Connection;
import java.sql.ResultSet;

//import javax.swing.UIManager;
//import javax.swing.SwingUtilities;

import java.sql.Statement;
//import java.text.SimpleDateFormat;
//import java.util.ArrayList;
//import java.util.logging.Level;
//import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.statistics.HistogramDataset;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;
//import javax.swing.event.DocumentEvent;
//import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;


public class Dahboard extends javax.swing.JFrame {
private boolean isSidebarVisible = false;

private Rectangle barChartOriginalBounds;
private Rectangle lineChartOriginalBounds;
private Rectangle histogramOriginalBounds;
private Rectangle tableOriginalBounds;



   //private boolean isDark = false; // Default to Light mode

    public Dahboard() {
        initComponents();
       
    


       barChartOriginalBounds = panelBarChart.getBounds();
lineChartOriginalBounds = panelLineChart.getBounds();
histogramOriginalBounds = histogramPanel.getBounds();
//ableOriginalBounds = studnettable.getBounds();
//
//        sidePanel.setPreferredSize(new Dimension(0, sidePanel.getHeight()));
//        sidePanel.revalidate();
//
//         sidePanel.setVisible(false);
//        styleDahboardButton(addstudent);
//        styleDahboardButton(viewstudent);
//        styleDahboardButton(managestudent);
//        styleDahboardButton(DeleteStudnet);
//        styleDahboardButton(qrcode1);
//        styleDahboardButton(viewqrcode);
//        styleDahboardButton(markattendance);
//        styleDahboardButton(viewattendance);
//        styleDahboardButton(logout);
//      //  styleDahboardButton(report);


//         UIStyle.styleButton(addstudent); // Replace myButton with your actual button variable
//UIStyle.styleTextField(myTextField);
       // BDUtility.setImage(this, "images/dash-bg.jpg", 1366, 768);
        this.getRootPane().setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.BLACK));
       
    }
   
    
    
public void showPieChart() {
    DefaultPieDataset pieDataset = new DefaultPieDataset();

    try {
        Connection con = ConnectionProvider.getCon();
        Statement st = con.createStatement();

        String query = "SELECT department, COUNT(*) as total FROM userdetails GROUP BY department";
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            String department = rs.getString("department");
            int count = rs.getInt("total");
            pieDataset.setValue(department, count);
        }

        rs.close();
        st.close();
        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }

    JFreeChart pieChart = ChartFactory.createPieChart(
        "Students by Department",
        pieDataset,
        true,
        true,
        false
    );

    // Enable anti-aliasing for better quality
    pieChart.setAntiAlias(true);
    pieChart.getRenderingHints().put(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

    PiePlot piePlot = (PiePlot) pieChart.getPlot();
    piePlot.setBackgroundPaint(Color.white);
    piePlot.setOutlineVisible(false); // Optional: remove black border

    // Custom colors (optional)
//    piePlot.setSectionPaint("IT", new Color(102, 204, 255));
//    piePlot.setSectionPaint("Business", new Color(255, 153, 102));
//    piePlot.setSectionPaint("Engineering", new Color(204, 255, 102));
//    piePlot.setSectionPaint("Nursing", new Color(255, 102, 178));
    // You can add more based on your departments

    ChartPanel chartPanel = new ChartPanel(pieChart);
    chartPanel.setMouseWheelEnabled(true); // Optional: zoom with scroll
    chartPanel.setPreferredSize(new Dimension(panelBarChart.getWidth(), panelBarChart.getHeight()));

    panelBarChart.removeAll();
    panelBarChart.setLayout(new BorderLayout());
    panelBarChart.add(chartPanel, BorderLayout.CENTER);
    panelBarChart.validate();
    
}



    public void showLineChart() {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();

    try {
        Connection con = ConnectionProvider.getCon();
        Statement st = con.createStatement();

        String query = "SELECT date, status, COUNT(*) as total FROM studentattendance GROUP BY date, status ORDER BY date";
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            String date = rs.getString("date");
            String status = rs.getString("status");
            int count = rs.getInt("total");

            // status = series (e.g., Present, Absent), date = category (x-axis), count = value (y-axis)
            dataset.addValue(count, status, date);
        }

        rs.close();
        st.close();
        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }

    // Create the line chart
    JFreeChart linechart = ChartFactory.createLineChart(
            "Attendance Status Over Time",   // chart title
            "Date",                          // x-axis label
            "Number of Students",            // y-axis label
            dataset,                         // dataset
            PlotOrientation.VERTICAL,
            true, true, false                // legend, tooltips, URLs
    );

    CategoryPlot plot = linechart.getCategoryPlot();
    plot.setBackgroundPaint(Color.white);
    plot.setRangeGridlinePaint(Color.gray);

    // Customize line colors
    LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();
    renderer.setSeriesPaint(0, new Color(102, 255, 102));  // Present
    renderer.setSeriesPaint(1, new Color(255, 102, 102));  // Absent
    renderer.setSeriesPaint(2, new Color(255, 204, 102));  // Late

    ChartPanel chartPanel = new ChartPanel(linechart);
    panelLineChart.removeAll();
    panelLineChart.setLayout(new BorderLayout());
    panelLineChart.add(chartPanel, BorderLayout.CENTER);
    panelLineChart.validate();
}

    
    //BarChart
    public void showBarChart() {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();

    try {
        Connection con = ConnectionProvider.getCon();
        Statement st = con.createStatement();

        // Query: Count total attendance records per date
        String query = "SELECT date, COUNT(*) as total FROM studentattendance GROUP BY date ORDER BY date";
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            String date = rs.getString("date");  // assuming date is stored as a String
            int total = rs.getInt("total");

            dataset.setValue(total, "Attendance", date);
        }

        rs.close();
        st.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    JFreeChart chart = ChartFactory.createBarChart(
            "Attendance Count Per Date",  // Chart title
            "Date",                      // X-axis label
            "Count",                     // Y-axis label
            dataset,
            PlotOrientation.VERTICAL,
            false,                      
            true,
            false
    );

    CategoryPlot categoryPlot = chart.getCategoryPlot();
    categoryPlot.setBackgroundPaint(Color.WHITE);

    BarRenderer renderer = (BarRenderer) categoryPlot.getRenderer();
    Color clr = new Color(0, 102, 204);  // nice blue color, customize as you like
    renderer.setSeriesPaint(0, clr);

    ChartPanel barChartPanel = new ChartPanel(chart);
    Barchart.removeAll();
    Barchart.setLayout(new BorderLayout());
    Barchart.add(barChartPanel, BorderLayout.CENTER);
    Barchart.validate();
}

    
//histogram
 public void showHistogram() {
    List<Double> hourList = new ArrayList<>();

    try {
        Connection con = ConnectionProvider.getCon(); // Your DB connection
        Statement st = con.createStatement();

        // Assumes checkin_time is in format "YYYY-MM-DD HH:MM:SS"
        String query = "SELECT checkin_time FROM studentattendance";
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            String timestamp = rs.getString("checkin_time");

            // Extract hour part safely
            String[] parts = timestamp.split(" ");
            if (parts.length > 1) {
                String timePart = parts[1]; // "HH:MM:SS"
                String hour = timePart.split(":")[0]; // "HH"
                hourList.add(Double.parseDouble(hour));
            }
        }

        rs.close();
        st.close();
        con.close();
    } catch (Exception e) {
        e.printStackTrace();
    }

    if (!hourList.isEmpty()) {
        // Convert List<Double> to array
        double[] values = hourList.stream().mapToDouble(Double::doubleValue).toArray();

        HistogramDataset dataset = new HistogramDataset();
        dataset.addSeries("Check-in Hours", values, 12); // 12 hourly bins

        JFreeChart chart = ChartFactory.createHistogram(
            "Histogram of Check-in Hours",
            "Hour of Day",
            "Frequency",
            dataset,
            PlotOrientation.VERTICAL,
            false,
            true,
            false
        );

        XYPlot plot = chart.getXYPlot();
        plot.setBackgroundPaint(Color.WHITE);

        ChartPanel chartPanel = new ChartPanel(chart);
        histogramPanel.removeAll();
        histogramPanel.setLayout(new BorderLayout());
        histogramPanel.add(chartPanel, BorderLayout.CENTER);
        histogramPanel.validate();
    } else {
        System.out.println("No data found to generate histogram.");
    }
}















    

private void styleDahboardButton(javax.swing.JButton button) {
//    button.setContentAreaFilled(false);
//    button.setOpaque(true);
//    button.setBackground(new Color(33, 150, 243)); // Flat blue
//    button.setForeground(Color.WHITE);
//    button.setFont(new Font("Segoe UI", Font.BOLD, 16));
//    button.setFocusPainted(false);
//    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
//    button.setBorder(BorderFactory.createCompoundBorder(
//        BorderFactory.createLineBorder(new Color(30, 136, 229), 2),  // Shadow-like border
//        BorderFactory.createEmptyBorder(12, 25, 12, 25)              // Padding inside the button
//    ));

    // Rounded corners and gradient hover effect
    button.addMouseListener(new java.awt.event.MouseAdapter() {
//        public void mouseEntered(java.awt.event.MouseEvent evt) {
//            button.setBackground(new Color(0, 188, 212)); // Teal-like hover
//        }

//        public void mouseExited(java.awt.event.MouseEvent evt) {
//            button.setBackground(new Color(33, 150, 243)); // Original blue
//        }
    });
}



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        estiloTablaHeader1 = new rojerusan.necesario.EstiloTablaHeader();
        rSTableMetroBeanInfo1 = new rojerusan.RSTableMetroBeanInfo();
        sidePanel = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        logout = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        viewstudent = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        managestudent = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        DeleteStudnet = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        qrcode1 = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        viewqrcode = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        markattendance = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        viewattendance = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        addstudent = new javax.swing.JButton();
        btnPrintReport = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        menuBarLabel = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnexsit = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        studnettable = new rojerusan.RSTableMetro();
        panelBarChart = new javax.swing.JPanel();
        panelLineChart = new javax.swing.JPanel();
        Barchart = new javax.swing.JPanel();
        histogramPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1266, 668));
        setUndecorated(true);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sidePanel.setBackground(new java.awt.Color(23, 27, 36));
        sidePanel.setBorder(new javax.swing.border.MatteBorder(null));
        sidePanel.setInheritsPopupMenu(true);
        sidePanel.setMinimumSize(new java.awt.Dimension(123, 493));
        sidePanel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                sidePanelKeyPressed(evt);
            }
        });
        sidePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(51, 51, 51));

        logout.setBackground(new java.awt.Color(0, 0, 0));
        logout.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        logout.setForeground(new java.awt.Color(255, 0, 0));
        logout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8_login_rounded_16px_1.png"))); // NOI18N
        logout.setText("Log Out");
        logout.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(logout, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(logout)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, -1, -1));

        jPanel6.setBackground(new java.awt.Color(51, 51, 51));

        viewstudent.setBackground(new java.awt.Color(0, 0, 0));
        viewstudent.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        viewstudent.setForeground(new java.awt.Color(255, 255, 255));
        viewstudent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        viewstudent.setText("View Students");
        viewstudent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewstudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewstudentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(viewstudent, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(viewstudent)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, -1));

        jPanel7.setBackground(new java.awt.Color(51, 51, 51));

        managestudent.setBackground(new java.awt.Color(0, 0, 0));
        managestudent.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        managestudent.setForeground(new java.awt.Color(255, 255, 255));
        managestudent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        managestudent.setText("Manage Student");
        managestudent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        managestudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                managestudentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(managestudent, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(managestudent)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        jPanel8.setBackground(new java.awt.Color(51, 51, 51));

        DeleteStudnet.setBackground(new java.awt.Color(0, 0, 0));
        DeleteStudnet.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        DeleteStudnet.setForeground(new java.awt.Color(255, 255, 255));
        DeleteStudnet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        DeleteStudnet.setText("Delete Student");
        DeleteStudnet.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DeleteStudnet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteStudnetActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(DeleteStudnet, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(DeleteStudnet)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, -1, -1));

        jPanel9.setBackground(new java.awt.Color(51, 51, 51));

        qrcode1.setBackground(new java.awt.Color(0, 0, 0));
        qrcode1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        qrcode1.setForeground(new java.awt.Color(255, 255, 255));
        qrcode1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        qrcode1.setText("Genrate QR Code");
        qrcode1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        qrcode1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                qrcode1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(qrcode1, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(qrcode1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, -1, -1));

        jPanel10.setBackground(new java.awt.Color(51, 51, 51));

        viewqrcode.setBackground(new java.awt.Color(0, 0, 0));
        viewqrcode.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        viewqrcode.setForeground(new java.awt.Color(255, 255, 255));
        viewqrcode.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        viewqrcode.setText("View QR Code");
        viewqrcode.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewqrcode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewqrcodeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(viewqrcode, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(viewqrcode)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, -1, -1));

        jPanel11.setBackground(new java.awt.Color(51, 51, 51));

        markattendance.setBackground(new java.awt.Color(0, 0, 0));
        markattendance.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        markattendance.setForeground(new java.awt.Color(255, 255, 255));
        markattendance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        markattendance.setText("Mark Attendance");
        markattendance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        markattendance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                markattendanceActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(markattendance, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(markattendance)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, -1, -1));

        jPanel5.setBackground(new java.awt.Color(51, 51, 51));

        viewattendance.setBackground(new java.awt.Color(0, 0, 0));
        viewattendance.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        viewattendance.setForeground(new java.awt.Color(255, 255, 255));
        viewattendance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        viewattendance.setText("View Attendance");
        viewattendance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewattendance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewattendanceActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(viewattendance, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(viewattendance)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, -1, -1));

        jPanel12.setBackground(new java.awt.Color(51, 51, 51));

        addstudent.setBackground(new java.awt.Color(0, 0, 0));
        addstudent.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        addstudent.setForeground(new java.awt.Color(255, 255, 255));
        addstudent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/add_user_group_woman_man_24px.png"))); // NOI18N
        addstudent.setText("Add Student");
        addstudent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        addstudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addstudentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(addstudent, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(addstudent)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        sidePanel.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        btnPrintReport.setText("Report");
        btnPrintReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintReportActionPerformed(evt);
            }
        });
        sidePanel.add(btnPrintReport, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 480, 210, 31));

        getContentPane().add(sidePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 63, 239, 530));

        jPanel3.setBackground(new java.awt.Color(52, 152, 219));

        menuBarLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons8_menu_48px_1.png"))); // NOI18N
        menuBarLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                menuBarLabelMouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Welcome to Attendance Management System");

        btnexsit.setBackground(new java.awt.Color(0, 0, 0));
        btnexsit.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnexsit.setForeground(new java.awt.Color(255, 255, 255));
        btnexsit.setText("X");
        btnexsit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnexsitActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(menuBarLabel)
                .addGap(296, 296, 296)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 481, Short.MAX_VALUE)
                .addComponent(btnexsit)
                .addGap(145, 145, 145))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(menuBarLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(btnexsit)))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1400, 50));

        studnettable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Gender", "Email", "Contact", "Department", "Year", "Compus", "ImageName"
            }
        ));
        studnettable.setColorBackgoundHead(new java.awt.Color(52, 152, 219));
        studnettable.setColorBordeFilas(new java.awt.Color(52, 152, 219));
        studnettable.setColorBordeHead(new java.awt.Color(52, 152, 219));
        studnettable.setColorFilasBackgound2(new java.awt.Color(255, 255, 255));
        studnettable.setColorFilasForeground1(new java.awt.Color(52, 152, 219));
        studnettable.setColorFilasForeground2(new java.awt.Color(52, 152, 219));
        studnettable.setColorSelBackgound(new java.awt.Color(52, 152, 219));
        studnettable.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 12)); // NOI18N
        studnettable.setFuenteFilas(new java.awt.Font("Yu Gothic UI Light", 1, 12)); // NOI18N
        studnettable.setFuenteFilasSelect(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        studnettable.setFuenteHead(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        studnettable.setRowHeight(32);
        jScrollPane2.setViewportView(studnettable);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 350, 580, 250));

        panelBarChart.setLayout(new java.awt.BorderLayout());
        getContentPane().add(panelBarChart, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 70, 310, 220));

        panelLineChart.setLayout(new java.awt.BorderLayout());
        getContentPane().add(panelLineChart, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 70, 310, 220));

        Barchart.setLayout(new java.awt.BorderLayout());
        getContentPane().add(Barchart, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 70, 310, 220));

        histogramPanel.setLayout(new java.awt.BorderLayout());
        getContentPane().add(histogramPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 350, 420, 290));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
            int result = JOptionPane.showConfirmDialog(
                this,
                "Do you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (result == JOptionPane.YES_OPTION) {
            // Close the dashboard
            this.dispose();

            // Open login form
            Login login = new Login();
            login.setVisible(true);
        }
    }//GEN-LAST:event_logoutActionPerformed

    private void viewstudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewstudentActionPerformed
          BDUtility.openForm(ViewStudent.class.getSimpleName(), new ViewStudent());
    }//GEN-LAST:event_viewstudentActionPerformed

    private void managestudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_managestudentActionPerformed
        // TODO add your handling code here:
        BDUtility.openForm(manageStudent.class.getSimpleName(), new manageStudent());
    }//GEN-LAST:event_managestudentActionPerformed

    private void DeleteStudnetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteStudnetActionPerformed
        // TODO add your handling code here:
          BDUtility.openForm(manageStudent.class.getSimpleName(), new DeleteStudent());
    }//GEN-LAST:event_DeleteStudnetActionPerformed

    private void qrcode1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qrcode1ActionPerformed
        // TODO add your handling code here:
           BDUtility.openForm(manageStudent.class.getSimpleName(), new GenerateQR());
    }//GEN-LAST:event_qrcode1ActionPerformed

    private void viewqrcodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewqrcodeActionPerformed
        // TODO add your handling code here:
         BDUtility.openForm(manageStudent.class.getSimpleName(), new ViewQRs());
    }//GEN-LAST:event_viewqrcodeActionPerformed

    private void markattendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_markattendanceActionPerformed
        // TODO add your handling code here:
         BDUtility.openForm(manageStudent.class.getSimpleName(), new MarkAttendance());
    }//GEN-LAST:event_markattendanceActionPerformed

    private void viewattendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewattendanceActionPerformed
        // TODO add your handling code here:
        BDUtility.openForm(manageStudent.class.getSimpleName(), new ViewAttendance());
    }//GEN-LAST:event_viewattendanceActionPerformed

    private void addstudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addstudentActionPerformed
        // TODO add your handling code here:
        BDUtility.openForm(StudentRegistration.class.getSimpleName(), new StudentRegistration());
    }//GEN-LAST:event_addstudentActionPerformed

    private void formComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        try{
        fetchStudent(null);
        }catch(Exception ex){
            ex.printStackTrace();
        }
         try {
        showPieChart(); 
    } catch (Exception ex) {
        ex.printStackTrace();
    }
          try {
        showLineChart(); 
    } catch (Exception ex) {
        ex.printStackTrace();
    }
          try{
              showBarChart();
          }catch(Exception ex){
              
             ex.printStackTrace();
          }
          try{
              showHistogram();
          }catch(Exception ex){
              ex.printStackTrace();
          }
        
    }//GEN-LAST:event_formComponentShown

    
   private Timer slideTimer;
   private int sidebarWidth = 200;
   private int animationSpeed = 10; 
    
   
    private void menuBarLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_menuBarLabelMouseClicked
//    isSidebarVisible = !isSidebarVisible;
//    sidePanel.setVisible(isSidebarVisible);

 

    }//GEN-LAST:event_menuBarLabelMouseClicked

    private void btnexsitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexsitActionPerformed
        // TODO add your handling code here:
        this.hide();
    }//GEN-LAST:event_btnexsitActionPerformed

    private void btnPrintReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintReportActionPerformed

       
    JFrame reportFrame = new JFrame("Student Attendance Report");
    reportFrame.setSize(800, 600);
    reportFrame.setLayout(new BorderLayout());

    // Table Model and Table
    DefaultTableModel tableModel = new DefaultTableModel();
    tableModel.setColumnIdentifiers(new Object[]{"ID", "Name", "Date", "Check-in Time", "Status"});

    JTable table = new JTable(tableModel);
    JScrollPane scrollPane = new JScrollPane(table);
    reportFrame.add(scrollPane, BorderLayout.CENTER);

    // Database connection and fetching records
    try {
        Connection con = ConnectionProvider.getCon();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT studentattendance.studentid, userdetails.name, studentattendance.date, studentattendance.checkin_time, studentattendance.status FROM studentattendance INNER JOIN userdetails ON studentattendance.studentid = userdetails.id");

        while (rs.next()) {
            int id = rs.getInt("studentid");
            String name = rs.getString("name");
            String date = rs.getString("date");
            String checkIn = rs.getString("checkin_time");
            String status = rs.getString("status");

            tableModel.addRow(new Object[]{id, name, date, checkIn, status});
        }

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error loading data: " + ex.getMessage());
    }

    // FILTER PANEL: search by ID/name and date
    JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JLabel lblSearch = new JLabel("Search (ID or Name): ");
    JTextField txtSearch = new JTextField(15);
    JLabel lblDate = new JLabel("Date (yyyy-mm-dd): ");
    JTextField txtDate = new JTextField(10);
    JButton btnApplyFilter = new JButton("Apply Filter");

    filterPanel.add(lblSearch);
    filterPanel.add(txtSearch);
    filterPanel.add(lblDate);
    filterPanel.add(txtDate);
    filterPanel.add(btnApplyFilter);
    reportFrame.add(filterPanel, BorderLayout.NORTH);

    // Filter logic using TableRowSorter
    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
    table.setRowSorter(sorter);

    btnApplyFilter.addActionListener(e -> {
        String searchText = txtSearch.getText().trim();
        String dateText = txtDate.getText().trim();

        List<RowFilter<Object, Object>> filters = new ArrayList<>();

        if (!searchText.isEmpty()) {
            filters.add(RowFilter.regexFilter("(?i)" + searchText, 0, 1)); // ID or Name
        }

        if (!dateText.isEmpty()) {
            filters.add(RowFilter.regexFilter(dateText, 2)); // Date column
        }

        RowFilter<Object, Object> combinedFilter = filters.isEmpty() ? null :
                RowFilter.andFilter(filters);
        sorter.setRowFilter(combinedFilter);
    });

    // Print Button (prints only filtered rows)
    JButton btnPrint = new JButton("Print Report");
    btnPrint.addActionListener(e -> {
        try {
            boolean complete = table.print();
            if (complete) {
                JOptionPane.showMessageDialog(null, "Printed Successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Print Canceled");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Print Failed: " + ex.getMessage());
        }
    });

    JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    southPanel.add(btnPrint);
    reportFrame.add(southPanel, BorderLayout.SOUTH);

    reportFrame.setLocationRelativeTo(null);
    reportFrame.setVisible(true);
}


   private void btnReportActionPerformed(java.awt.event.ActionEvent evt) {
//    // Create a new frame to show the report
//    JFrame reportFrame = new JFrame("Attendance Report");
//    reportFrame.setSize(800, 500);
//    reportFrame.setLocationRelativeTo(null);
//    reportFrame.setLayout(new BorderLayout());
//    
//    // Create a panel at the top for filtering/searching
//    JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
//    JLabel lblSearch = new JLabel("Search (ID or Name): ");
//    JTextField txtSearch = new JTextField(20);
//    filterPanel.add(lblSearch);
//    filterPanel.add(txtSearch);
//    reportFrame.add(filterPanel, BorderLayout.NORTH);
//    
//    // Define the table's column names; including "Student ID" and "Name" for filtering
//    String[] columnNames = {"Student ID", "Name", "Date", "Check-in Time", "Status"};
//    DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
//    JTable table = new JTable(tableModel);
//    
//    // Use a TableRowSorter for filtering functionality
//    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
//    table.setRowSorter(sorter);
//    
//    // Load attendance data from the database and fill the table model
//    try {
//        Connection con = ConnectionProvider.getCon();
//        // Adjust the query as needed based on your DB schema
//        String query = "SELECT s.id as 'Student ID', s.name as 'Name', a.date, a.checkin_time, a.status "
//                     + "FROM studentattendance a JOIN userdetails s ON s.id = a.studentid";
//        Statement st = con.createStatement();
//        ResultSet rs = st.executeQuery(query);
//        while (rs.next()) {
//            String studentID = rs.getString("Student ID");
//            String studentName = rs.getString("Name");
//            String date = rs.getString("date");
//            String checkinTime = rs.getString("checkin_time");
//            String status = rs.getString("status");
//            tableModel.addRow(new Object[]{studentID, studentName, date, checkinTime, status});
//        }
//    } catch (Exception e) {
//        e.printStackTrace();
//        JOptionPane.showMessageDialog(null, "Error loading data");
//    }
//    
//    // Attach a DocumentListener to the search text field for real-time filtering
//    txtSearch.getDocument().addDocumentListener(new DocumentListener() {
//        public void insertUpdate(DocumentEvent e) { applyFilter(); }
//        public void removeUpdate(DocumentEvent e) { applyFilter(); }
//        public void changedUpdate(DocumentEvent e) { applyFilter(); }
//        
//        public void applyFilter() {
//            String text = txtSearch.getText();
//            if (text.trim().length() == 0) {
//                sorter.setRowFilter(null);
//            } else {
//                // Apply case-insensitive regex filter on columns 0 (Student ID) and 1 (Name)
//                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1));
//            }
//        }
//    });
//    
//    // Add the table into a scroll pane and then add it to the center of the frame
//    JScrollPane scrollPane = new JScrollPane(table);
//    reportFrame.add(scrollPane, BorderLayout.CENTER);
//    
//    // Create a panel at the bottom for the Print button
//    JPanel bottomPanel = new JPanel();
//    JButton btnPrint = new JButton("Print");
//    btnPrint.setFont(new Font("Segoe UI", Font.BOLD, 16));
//    btnPrint.addActionListener(new ActionListener() {
//        public void actionPerformed(ActionEvent e) {
//            try {
//                // Print the JTable (this will print only the visible, filtered rows)
//                boolean complete = table.print();
//                if (complete) {
//                    JOptionPane.showMessageDialog(null, "Printed Successfully");
//                } else {
//                    JOptionPane.showMessageDialog(null, "Print Canceled");
//                }
//            } catch (Exception ex) {
//                ex.printStackTrace();
//                JOptionPane.showMessageDialog(null, "Print Failed: " + ex.getMessage());
//            }
//        }
//    });
//    bottomPanel.add(btnPrint);
//    reportFrame.add(bottomPanel, BorderLayout.SOUTH);
//    
//    reportFrame.setVisible(true);
//


    }//GEN-LAST:event_btnPrintReportActionPerformed

    private void sidePanelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sidePanelKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_sidePanelKeyPressed

   

   private void fetchStudent(String searchText) throws Exception {
    DefaultTableModel model = new DefaultTableModel(
        new String[] { "id", "name", "gender", "email", "contact", "department", "year", "compus", "imagename" }, 0
    );

    studnettable.setModel(model); 

    Connection conn = ConnectionProvider.getCon();
    Statement st = conn.createStatement();
    String query;

    if (searchText == null || searchText.trim().isEmpty()) {
        query = "SELECT * FROM userdetails";
    } else {
        query = "SELECT * FROM userdetails WHERE name LIKE '%" + searchText + "%' OR email LIKE '%" + searchText + "%'";
    }

    ResultSet rs = st.executeQuery(query);
    while (rs.next()) {
        System.out.println("Fetched student: " + rs.getString("name")); // debug line

        model.addRow(new Object[] {
            rs.getString("id"),
            rs.getString("name"),
            rs.getString("gender"),
            rs.getString("email"),
            rs.getString("contact"),
            rs.getString("department"),
            rs.getString("year"),
            rs.getString("compus"),  
            rs.getString("imagename")
        });
    }

    rs.close();
    st.close();
    conn.close();
}


          
    
    
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
           UIManager.setLookAndFeel(new FlatIntelliJLaf());
           // FlatMacDarkLaf.setup();
            FlatIntelliJLaf.setup();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dahboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Barchart;
    private javax.swing.JButton DeleteStudnet;
    private javax.swing.JButton addstudent;
    private javax.swing.JButton btnPrintReport;
    private javax.swing.JButton btnexsit;
    private rojerusan.necesario.EstiloTablaHeader estiloTablaHeader1;
    private javax.swing.JPanel histogramPanel;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton logout;
    private javax.swing.JButton managestudent;
    private javax.swing.JButton markattendance;
    private javax.swing.JLabel menuBarLabel;
    private javax.swing.JPanel panelBarChart;
    private javax.swing.JPanel panelLineChart;
    private javax.swing.JButton qrcode1;
    private rojerusan.RSTableMetroBeanInfo rSTableMetroBeanInfo1;
    private javax.swing.JPanel sidePanel;
    private rojerusan.RSTableMetro studnettable;
    private javax.swing.JButton viewattendance;
    private javax.swing.JButton viewqrcode;
    private javax.swing.JButton viewstudent;
    // End of variables declaration//GEN-END:variables
}
