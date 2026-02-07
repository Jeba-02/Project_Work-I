
package Auth;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import Auth.DBconnect;


import com.toedter.calendar.JCalendar;

import javax.swing.*;
import java.awt.*;
import java.util.Calendar;

@SuppressWarnings("unused")
public class CalendarFrame extends JFrame {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CalendarFrame(String loggedInUsername) {
        setTitle("Calendar - 2025");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JCalendar calendar = new JCalendar();

        // Set calendar year to 2025
        Calendar cal = calendar.getCalendar();
        cal.set(Calendar.YEAR, 2025);
        cal.set(Calendar.MONTH, Calendar.JANUARY);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        calendar.setCalendar(cal);

        add(calendar, BorderLayout.CENTER);
        calendar.addPropertyChangeListener("calendar", evt -> {
            Date selectedDate = calendar.getDate();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String formattedDate = sdf.format(selectedDate);

            try (Connection conn = DBconnect.connect()) {
                String sql = "SELECT title FROM calendar_events WHERE username = ? AND event_date = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, "guest"); // Change to actual username if needed
                stmt.setString(2, formattedDate);
                ResultSet rs = stmt.executeQuery();

                StringBuilder sb = new StringBuilder();
                while (rs.next()) {
                    sb.append("- ").append(rs.getString("title")).append("\n");
                }

                if (sb.length() == 0) {
                    sb.append("No events for ").append(formattedDate);
                }

                JOptionPane.showMessageDialog(this, sb.toString(), "Events on " + formattedDate, JOptionPane.INFORMATION_MESSAGE);
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error fetching events", "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        });

    }
}
