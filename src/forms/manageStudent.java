/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package forms;

import dao.ConnectionProvider;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import utility.BDUtility;
import java.sql.*;
import java.sql.ResultSet;
import java.util.Objects;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author shaima
 */
public class manageStudent extends javax.swing.JFrame {
    
    String uniqueReg = null;
    String exsitingImageName = null;
    BufferedImage originalImage = null;
    File selectedFile = null;
    
    public manageStudent() {
        initComponents();
        this.getRootPane().setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.BLACK));
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtname = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        radiofemale = new javax.swing.JRadioButton();
        radiomale = new javax.swing.JRadioButton();
        txtemail = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtcontact = new javax.swing.JTextField();
        txtdep = new javax.swing.JComboBox<>();
        Contact1 = new javax.swing.JLabel();
        Contact2 = new javax.swing.JLabel();
        txtyear = new javax.swing.JComboBox<>();
        txtcompus = new javax.swing.JComboBox<>();
        Contact3 = new javax.swing.JLabel();
        jInternalFrame1 = new javax.swing.JInternalFrame();
        lblimage = new javax.swing.JLabel();
        btnsearch = new javax.swing.JButton();
        btnclean = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnexsit1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btnupdate = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtname.setForeground(new java.awt.Color(0, 204, 204));
        getContentPane().add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 210, 215, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 210, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Gender");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, 57, -1));

        radiofemale.setText("Female");
        radiofemale.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radiofemaleItemStateChanged(evt);
            }
        });
        getContentPane().add(radiofemale, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 260, 78, -1));

        radiomale.setText("Male");
        radiomale.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                radiomaleItemStateChanged(evt);
            }
        });
        getContentPane().add(radiomale, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 260, 78, -1));

        txtemail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtemail.setForeground(new java.awt.Color(0, 204, 204));
        getContentPane().add(txtemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 150, 215, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Email");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 150, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Contact");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, -1, -1));

        txtcontact.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtcontact.setForeground(new java.awt.Color(0, 204, 204));
        getContentPane().add(txtcontact, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 310, 215, -1));

        txtdep.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtdep.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Department --", "Health Science", "Economics", "Informatics", "Education", "Business", "Engineering", "Social Science" }));
        getContentPane().add(txtdep, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 350, -1, -1));

        Contact1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Contact1.setText("Department");
        getContentPane().add(Contact1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, -1, -1));

        Contact2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Contact2.setText("Year");
        getContentPane().add(Contact2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, 38, -1));

        txtyear.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtyear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Year --", "2014", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024", "2025" }));
        getContentPane().add(txtyear, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 390, -1, -1));

        txtcompus.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtcompus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Compus --", "Hadaraawi Compus", "Main Compus", "Deero Mall ", "PG compus", "Fresh Compus", " " }));
        txtcompus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcompusActionPerformed(evt);
            }
        });
        getContentPane().add(txtcompus, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 440, -1, -1));

        Contact3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Contact3.setText("Compus");
        getContentPane().add(Contact3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 440, 64, -1));

        jInternalFrame1.setVisible(true);

        lblimage.setBackground(new java.awt.Color(51, 51, 51));
        lblimage.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblimageMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblimageMousePressed(evt);
            }
        });

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jInternalFrame1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblimage, javax.swing.GroupLayout.DEFAULT_SIZE, 396, Short.MAX_VALUE)
                .addContainerGap())
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jInternalFrame1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblimage, javax.swing.GroupLayout.DEFAULT_SIZE, 353, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(jInternalFrame1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, 420, -1));

        btnsearch.setBackground(new java.awt.Color(52, 152, 219));
        btnsearch.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnsearch.setForeground(new java.awt.Color(255, 255, 255));
        btnsearch.setText("Search");
        btnsearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsearchActionPerformed(evt);
            }
        });
        getContentPane().add(btnsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 150, 90, 30));

        btnclean.setBackground(new java.awt.Color(52, 152, 219));
        btnclean.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnclean.setForeground(new java.awt.Color(255, 255, 255));
        btnclean.setText("Clean");
        btnclean.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncleanActionPerformed(evt);
            }
        });
        getContentPane().add(btnclean, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 540, 81, 36));

        jPanel2.setBackground(new java.awt.Color(52, 152, 219));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Manage Students");

        btnexsit1.setBackground(new java.awt.Color(0, 0, 0));
        btnexsit1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnexsit1.setForeground(new java.awt.Color(255, 255, 255));
        btnexsit1.setText("X");
        btnexsit1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnexsit1ActionPerformed(evt);
            }
        });

        jLabel2.setForeground(new java.awt.Color(52, 152, 219));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/forms/add (1).png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(jLabel1)
                        .addContainerGap(366, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnexsit1)
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnexsit1)
                        .addGap(2, 2, 2)
                        .addComponent(jLabel1))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 100));

        btnupdate.setBackground(new java.awt.Color(52, 152, 219));
        btnupdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnupdate.setForeground(new java.awt.Color(255, 255, 255));
        btnupdate.setText("Update");
        btnupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnupdateActionPerformed(evt);
            }
        });
        getContentPane().add(btnupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 540, 84, 36));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void radiofemaleItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radiofemaleItemStateChanged
        
        if (radiofemale.isSelected()) {
            radiomale.setSelected(false);
        }
    }//GEN-LAST:event_radiofemaleItemStateChanged

    private void radiomaleItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_radiomaleItemStateChanged

        if (radiomale.isSelected()) {
            radiofemale.setSelected(false);
        }
    }//GEN-LAST:event_radiomaleItemStateChanged

    private void txtcompusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcompusActionPerformed
      
    }//GEN-LAST:event_txtcompusActionPerformed

    private void lblimageMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblimageMouseClicked
        JDialog dialog = new JDialog();
        dialog.setUndecorated(true);
        dialog.setSize(600, 400);
        JFileChooser filechooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("JPG Images", "jpg", "png");
        filechooser.setFileFilter(filter);
        filechooser.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getActionCommand().equals(JFileChooser.APPROVE_SELECTION)) {
                    selectedFile = filechooser.getSelectedFile();
                    try {
                        originalImage = ImageIO.read(selectedFile);
                        
                        int originalWidth = originalImage.getWidth();
                        int originalHeight = originalImage.getHeight();
                        
                        int labelWidth = lblimage.getWidth();
                        int labelHeight = lblimage.getHeight();
                        double scaleY = (double) labelHeight / originalHeight;
                        
                        double scale = Math.min(scaleY, scaleY);
                        
                        int scaledWidth = (int) (originalWidth * scale);
                        
                        double scaleX = (double) labelWidth / originalWidth;
                        int scaledHeight = (int) (originalHeight * scale);
                        
                        Image scaledImage = originalImage.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
                        ImageIcon icon = new ImageIcon(scaledImage);
                        lblimage.setIcon(icon);
                        
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                    
                }
                dialog.dispose();
            }
        });
        dialog.add(filechooser);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        

    }//GEN-LAST:event_lblimageMouseClicked

    private void lblimageMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblimageMousePressed
   
    }//GEN-LAST:event_lblimageMousePressed

  private void clearForm() {
        txtname.setText("");
        txtemail.setText("");
        txtcontact.setText("");
        txtdep.setSelectedIndex(0);
        txtyear.setSelectedIndex(0);
        txtcompus.setSelectedIndex(0);
        radiofemale.setSelected(false);
        radiomale.setSelected(false);
        lblimage.setIcon(null);
    }
    private void btnsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsearchActionPerformed
        String email = txtemail.getText().toString();
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        if (!email.matches(emailRegex)) {
            JOptionPane.showMessageDialog(null, "Invalid Email!", "Invalid", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Connection conn = ConnectionProvider.getCon();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("Select * from userdetails where email='" + email + "'");
            
            if (rs.next()) {
                txtname.setText(rs.getString("name"));
                if (rs.getString("gender").equalsIgnoreCase("Male")) {
                    radiomale.setSelected(true);
                    radiofemale.setSelected(false);
                } else {
                    radiofemale.setSelected(true);
                    radiomale.setSelected(false);
                }
                txtcontact.setText(rs.getString("contact"));
                txtdep.setSelectedItem(rs.getString("department"));
                txtyear.setSelectedItem(rs.getString("year"));
                txtcompus.setSelectedItem(rs.getString("compus"));
                // uniqueReg = rs.getString("uniqueregid");
                String imageNameDB = rs.getString("imagename");
                exsitingImageName = Objects.isNull(imageNameDB) || imageNameDB.isEmpty() ? null : imageNameDB;
                if (!Objects.isNull(exsitingImageName)) {
                    String imagePath = BDUtility.getPath("images" + File.separator + exsitingImageName);
                    File imageFile = new File(imagePath);
                    if (imageFile.exists()) {
                        ImageIcon icon = new ImageIcon(imagePath);
                        Image image = icon.getImage().getScaledInstance(322, 286, Image.SCALE_SMOOTH);
                        ImageIcon resizedIcon = new ImageIcon(image);
                        lblimage.setIcon(resizedIcon);
                    } else {
                        lblimage.setIcon(null);
                    }
                } else {
                    lblimage.setIcon(null);
                }

                // You can optionally set image here too
                // ...
            } else {
                JOptionPane.showMessageDialog(null, "Email not found", "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }

    }//GEN-LAST:event_btnsearchActionPerformed

    private void btncleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncleanActionPerformed
        clearForm();

    }//GEN-LAST:event_btncleanActionPerformed

    private void btnexsit1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexsit1ActionPerformed
        // TODO add your handling code here:
        this.hide();
    }//GEN-LAST:event_btnexsit1ActionPerformed

    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed

    try {
        String name = txtname.getText().toString();
        String gender = "";
        if (radiofemale.isSelected()) gender = "Female";
        else if (radiomale.isSelected()) gender = "Male";

        String email = txtemail.getText().toString();
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        if (!email.matches(emailRegex)) {
            JOptionPane.showMessageDialog(null, "Invalid Email!", "Invalid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String contact = txtcontact.getText().toString();
        String campus = txtcompus.getSelectedItem().toString();
        String year = txtyear.getSelectedItem().toString();
        String department = txtdep.getSelectedItem().toString();

        String contactReg = "^\\d{7}$";
        if (!contact.matches(contactReg)) {
            JOptionPane.showMessageDialog(null, "Invalid Contact Number", "Invalid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (name.isEmpty() || email.isEmpty() || gender.isEmpty() || contact.isEmpty()
                || campus.equals("-- Select Campus --") || year.equals("-- Select Year --")
                || department.equals("-- Select Department --")) {
            JOptionPane.showMessageDialog(null, "One or more fields are missing", "Field Empty", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = ConnectionProvider.getCon();
        String checkQuery = "SELECT * FROM userdetails WHERE email = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, email);
        ResultSet rs = checkStmt.executeQuery();

        if (!rs.next()) {
            JOptionPane.showMessageDialog(null, "Email not found", "Not Found", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String imageName = saveImage(email);
        String updateQuery;
        PreparedStatement preparedstm;

        if (imageName != null) {
            updateQuery = "UPDATE userdetails SET name=?, gender=?, contact=?, department=?, year=?, compus=?, imagename=? WHERE email=?";
            preparedstm = conn.prepareStatement(updateQuery);
            preparedstm.setString(1, name);
            preparedstm.setString(2, gender);
            preparedstm.setString(3, contact);
            preparedstm.setString(4, department);
            preparedstm.setString(5, year);
            preparedstm.setString(6, campus);
            preparedstm.setString(7, imageName);
            preparedstm.setString(8, email);
        } else {
            updateQuery = "UPDATE userdetails SET name=?, gender=?, contact=?, department=?, year=?, compus=? WHERE email=?";
            preparedstm = conn.prepareStatement(updateQuery);
            preparedstm.setString(1, name);
            preparedstm.setString(2, gender);
            preparedstm.setString(3, contact);
            preparedstm.setString(4, department);
            preparedstm.setString(5, year);
            preparedstm.setString(6, campus);
            preparedstm.setString(7, email);
        }

        preparedstm.executeUpdate();
        JOptionPane.showMessageDialog(null, "Student Updated Successfully!");
        clearForm();

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
    }


               
               
               
               
       
    }//GEN-LAST:event_btnupdateActionPerformed

       private String saveImage(String email) {
        if (originalImage != null && selectedFile != null) {
            try {
               String savePath = BDUtility.getPath("images" + File.separator);

                String extension = BDUtility.getFileExtension(selectedFile.getName());
                String imageName = email + "." + extension;
                File saveFile = new File(savePath + imageName);
                BufferedImage scaledImage = BDUtility.scaleImage(originalImage, ImageIO.read(selectedFile));
                ImageIO.write(scaledImage, extension, saveFile);
                return imageName;
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return null;
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(manageStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(manageStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(manageStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(manageStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new manageStudent().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Contact1;
    private javax.swing.JLabel Contact2;
    private javax.swing.JLabel Contact3;
    private javax.swing.JButton btnclean;
    private javax.swing.JButton btnexsit1;
    private javax.swing.JButton btnsearch;
    private javax.swing.JButton btnupdate;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblimage;
    private javax.swing.JRadioButton radiofemale;
    private javax.swing.JRadioButton radiomale;
    private javax.swing.JComboBox<String> txtcompus;
    private javax.swing.JTextField txtcontact;
    private javax.swing.JComboBox<String> txtdep;
    private javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtname;
    private javax.swing.JComboBox<String> txtyear;
    // End of variables declaration//GEN-END:variables
}
