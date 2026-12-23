package forms;

import com.formdev.flatlaf.FlatIntelliJLaf;
import java.awt.Color;
import javax.swing.BorderFactory;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import com.google.gson.Gson;
import dao.ConnectionProvider;
import java.io.ByteArrayOutputStream;
import java.io.File;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import utility.BDUtility;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import net.glxn.qrgen.core.image.ImageType;
import net.glxn.qrgen.javase.QRCode;

public class GenerateQR extends javax.swing.JFrame {

    public GenerateQR() {
        initComponents();
        this.getRootPane().setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.BLACK));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnexsit1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jInternalFrame1 = new javax.swing.JInternalFrame();
        lblimage = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        StudentTable = new javax.swing.JTable();
        btnsaveqr = new javax.swing.JButton();
        btnsaveat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });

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
        jLabel2.setText("Generate Student QRCode");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(113, 113, 113)
                .addComponent(btnexsit1))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(btnexsit1)
                .addGap(0, 68, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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
            .addComponent(lblimage, javax.swing.GroupLayout.DEFAULT_SIZE, 308, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jInternalFrame1Layout.createSequentialGroup()
                .addComponent(lblimage, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        StudentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Gender", "Email", "Contact", "Department", "Year", "Compus"
            }
        ));
        StudentTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                StudentTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(StudentTable);

        btnsaveqr.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnsaveqr.setText("Save QR");
        btnsaveqr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsaveqrActionPerformed(evt);
            }
        });

        btnsaveat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnsaveat.setText("Save QR at");
        btnsaveat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsaveatActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 548, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(btnsaveqr)
                        .addGap(48, 48, 48)
                        .addComponent(btnsaveat))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jInternalFrame1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(11, 11, 11))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jInternalFrame1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnsaveqr)
                            .addComponent(btnsaveat)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 387, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnexsit1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexsit1ActionPerformed
        // TODO add your handling code here:
        this.hide();
    }//GEN-LAST:event_btnexsit1ActionPerformed

    private void jPanel1ComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jPanel1ComponentShown
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel1ComponentShown

    private void lblimageMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblimageMouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_lblimageMouseClicked

    private void lblimageMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblimageMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_lblimageMousePressed

    private void formComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        DefaultTableModel model = (DefaultTableModel) StudentTable.getModel();
        Connection conn = ConnectionProvider.getCon();
        try {
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery("select * from userdetails");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("email"),
                    rs.getString("contact"),
                    rs.getString("department"),
                    rs.getString("year"),
                 rs.getString("compus"),});
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Somthing wrong.");
        }


    }//GEN-LAST:event_formComponentShown

    ByteArrayOutputStream out = null;
    String email = null;
    private void StudentTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_StudentTableMouseClicked
       int index = StudentTable.getSelectedRow();
       TableModel model = StudentTable.getModel();
       
       String id = model.getValueAt(index, 0).toString();
       String name = model.getValueAt(index, 1).toString();
        email = model.getValueAt(index, 3).toString();
      
       Map<String,String> data = new HashMap<>();
       data.put("id", id);
       data.put("name", name);
       data.put("email", email);
       
       Gson gson = new Gson();
       String jsonData = gson.toJson(data);
       
       out = QRCode.from(jsonData).withSize(322,286).to(ImageType.PNG).stream();
       try{
        byte[] imageData = out.toByteArray();
        ImageIcon icon = new ImageIcon(imageData);
        lblimage.setIcon(icon);
    }catch(Exception ex){
        ex.printStackTrace();
         JOptionPane.showMessageDialog(null, "Failed to generate QR code: " + ex.getMessage());
    }
    }//GEN-LAST:event_StudentTableMouseClicked

    private void btnsaveqrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveqrActionPerformed
     try{
         if(out == null){
             JOptionPane.showMessageDialog(this, "No QR Code Selected.!");
             return;
         }
         String defaultDir = BDUtility.getPath("qrCodes");
         File dir = new File(defaultDir);
         if(!dir.exists()){
             dir.mkdir();
         }
         
         File defaultFile = new File(dir,email+".jpg");
         try{
             java.nio.file.Files.write(defaultFile.toPath(), out.toByteArray());
             JOptionPane.showMessageDialog(null, "QR Code saved Successfully.");
         }catch(Exception ex){
             JOptionPane.showMessageDialog(this, "Error for saving QR Code!","Error",JOptionPane.ERROR_MESSAGE);
         }
         
     }catch(Exception ex){
         JOptionPane.showMessageDialog(null, "Somthing wrong check again");
     }
    }//GEN-LAST:event_btnsaveqrActionPerformed

    private void btnsaveatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveatActionPerformed
       try{
           if(out==null){
               JOptionPane.showMessageDialog(this, "No Qr Generated.");
               return;
           }
           JFileChooser chooser = new JFileChooser();
           chooser.setDialogTitle("Save QR Code at");
           chooser.setSelectedFile(new File(email + ".png"));
           int studentSelection = chooser.showSaveDialog(this);
           if(studentSelection == JFileChooser.APPROVE_OPTION){
               File fileToSave = chooser.getSelectedFile();
               try{
                   java.nio.file.Files.write(fileToSave.toPath(), out.toByteArray());
                   JOptionPane.showMessageDialog(this, "QR Code Saved Successfully");
               }catch(Exception ex){
                   JOptionPane.showMessageDialog(this, "There is an Error for saving QR Code","Error",JOptionPane.ERROR_MESSAGE);
               }
           }
       }catch(Exception ex){
           JOptionPane.showMessageDialog(null, "Somthing wrong, check again");
       }
    }//GEN-LAST:event_btnsaveatActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatIntelliJLaf());
            FlatMacLightLaf.setup();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GenerateQR().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable StudentTable;
    private javax.swing.JButton btnexsit1;
    private javax.swing.JButton btnsaveat;
    private javax.swing.JButton btnsaveqr;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblimage;
    // End of variables declaration//GEN-END:variables
}
