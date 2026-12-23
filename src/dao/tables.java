/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.Connection;
import javax.swing.JOptionPane;

public class tables {

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        try {
            con = ConnectionProvider.getCon();
            st = con.createStatement();

            if (!tableExists(st, "userdetails")) {

                st.executeUpdate(
                        "CREATE TABLE userdetails("
                        + "id INT AUTO_INCREMENT PRIMARY KEY, "
                        + "student_id VARCHAR(20) NOT NULL, "
                        + "name VARCHAR(255) NOT NULL, "
                        + "gender VARCHAR(50) NOT NULL, "
                        + "email VARCHAR(255) NOT NULL, "
                        + "contact VARCHAR(20) NOT NULL, "
                        + "department VARCHAR(100), "
                        + "year VARCHAR(20), "
                        + "compus VARCHAR(20), "
                        + "imagename VARCHAR(100)"
                         + ")"
                );

            }

            if (!tableExists(st, "studentattendance")) {
                st.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS studentattendance ("
                        + "studentid INT NOT NULL, "
                        + "date DATE NOT NULL, "
                        + "checkin_time DATETIME, "
                        + "status VARCHAR(20), "
                        + "PRIMARY KEY (studentid, date)"
                        + ")"
                );

            }
            JOptionPane.showMessageDialog(null, "Tables checked/created Successfully!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (st != null) {
                    st.close();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private static boolean tableExists(Statement st, String tableName) throws Exception {
        ResultSet resultSet = st.executeQuery("SHOW TABLES LIKE '" + tableName + "'");
        return resultSet.next();
    }
}
