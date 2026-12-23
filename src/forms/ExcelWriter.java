package forms;

import dao.ConnectionProvider;
import java.io.*;
import java.sql.Statement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.ss.usermodel.*;
import java.sql.Connection;

public class ExcelWriter {

    private static final String FILE_NAME = System.getProperty("user.home") + File.separator + "Desktop" + File.separator + "attendance.xlsx";

    public static void writeToExcel(String name, String department) {
        try {
            XSSFWorkbook workbook;
            XSSFSheet sheet;
            File file = new File(FILE_NAME);

            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                workbook = new XSSFWorkbook(fis);
                sheet = workbook.getSheetAt(0);
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Attendance");
                Row header = sheet.createRow(0);
                header.createCell(0).setCellValue("Name");
                header.createCell(1).setCellValue("department");
                header.createCell(2).setCellValue("Date/Time");
            }

            int lastRow = sheet.getLastRowNum();
            Row row = sheet.createRow(lastRow + 1);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String dateTime = LocalDateTime.now().format(formatter);

            row.createCell(0).setCellValue(name);
            row.createCell(1).setCellValue(department);
            row.createCell(2).setCellValue(dateTime);

            FileOutputStream fos = new FileOutputStream(FILE_NAME);
            workbook.write(fos);
            workbook.close();
            fos.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void writeFullBackup(String filePath) throws Exception {
    Connection con = ConnectionProvider.getCon();
    Statement st = con.createStatement();

    ResultSet rs = st.executeQuery("SELECT s.name, s.department, a.date, a.checkin_time, a.status FROM studentattendance a JOIN userdetails s ON s.id = a.studentid");

    Workbook workbook = new XSSFWorkbook();
    Sheet sheet = workbook.createSheet("Attendance Backup");

    Row header = sheet.createRow(0);
    header.createCell(0).setCellValue("Name");
    header.createCell(1).setCellValue("Department");
    header.createCell(2).setCellValue("Date");
    header.createCell(3).setCellValue("Check-in Time");
    header.createCell(4).setCellValue("Status");

    int rowNum = 1;
    while (rs.next()) {
        Row row = sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(rs.getString("name"));
        row.createCell(1).setCellValue(rs.getString("department"));
        row.createCell(2).setCellValue(rs.getString("date"));
        row.createCell(3).setCellValue(rs.getString("checkin_time"));
        row.createCell(4).setCellValue(rs.getString("status"));
    }

    FileOutputStream fos = new FileOutputStream(filePath);
    workbook.write(fos);
    fos.close();
    workbook.close();
}

}
