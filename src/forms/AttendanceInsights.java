
import java.sql.*;
import dao.ConnectionProvider;
public class AttendanceInsights {

    public static String generate() {
        StringBuilder insights = new StringBuilder();

        try {
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();

            // ✅ On-time rate today
            ResultSet rs1 = st.executeQuery("SELECT COUNT(*) FROM studentattendance WHERE date = CURDATE()");
            rs1.next();
            int totalToday = rs1.getInt(1);

            ResultSet rs2 = st.executeQuery("SELECT COUNT(*) FROM studentattendance WHERE date = CURDATE() AND status = 'Present'");
            rs2.next();
            int presentToday = rs2.getInt(1);

            double onTimeRate = (totalToday == 0) ? 0 : (presentToday * 100.0 / totalToday);
            insights.append("✅ On-time today: ").append(String.format("%.1f", onTimeRate)).append("%\n");

            // ⚠️ Most absences by department this week
            ResultSet rs3 = st.executeQuery("""
                SELECT department, COUNT(*) AS absents
                FROM studentattendance a
                JOIN userdetails u ON a.studentid = u.id
                WHERE a.status = 'Absent' AND a.date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY)
                GROUP BY department ORDER BY absents DESC LIMIT 1
            """);

            if (rs3.next()) {
                String dept = rs3.getString("department");
                insights.append("⚠️ Most absences this week: ").append(dept).append("\n");
            }

            // 🕒 Peak check-in hour
            ResultSet rs4 = st.executeQuery("""
                SELECT HOUR(checkin_time) AS hour, COUNT(*) AS count
                FROM studentattendance
                GROUP BY hour ORDER BY count DESC LIMIT 1
            """);

            if (rs4.next()) {
                int peakHour = rs4.getInt("hour");
                insights.append("🕒 Peak check-in time: ").append(peakHour).append(":00\n");
            }

        } catch (Exception e) {
            insights.append("⚠️ Unable to load insights.");
            e.printStackTrace();
        }

        return insights.toString();
    }
}
