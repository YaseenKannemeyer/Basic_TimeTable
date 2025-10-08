package mycput.ac.za.timetablegui;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TimetableGUI extends JFrame {
    public TimetableGUI() {
        setTitle("Weekly Timetable");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sidebar Panel
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(248, 249, 252));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(200, getHeight()));

        String[] sideItems = {"Dashboard", "Timetable", "Subjects", "Notifications", "Settings"};
        for (String item : sideItems) {
            JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            panel.setMaximumSize(new Dimension(200, 50));
            panel.setBackground(item.equals("Timetable") ? new Color(230, 240, 255) : new Color(248, 249, 252));

            JLabel icon = new JLabel();
            icon.setPreferredSize(new Dimension(30, 30));
            JLabel label = new JLabel(item);
            label.setFont(new Font("SansSerif", Font.PLAIN, 14));

            panel.add(icon);
            panel.add(label);

            if (item.equals("Notifications")) {
                JLabel badge = new JLabel("26");
                badge.setFont(new Font("SansSerif", Font.BOLD, 12));
                badge.setForeground(Color.WHITE);
                badge.setOpaque(true);
                badge.setBackground(Color.PINK);
                badge.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
                badge.setHorizontalAlignment(SwingConstants.CENTER);
                badge.setVerticalAlignment(SwingConstants.CENTER);
                panel.add(Box.createHorizontalStrut(5));
                panel.add(badge);
            }

            sidebar.add(panel);
        }

        // Logout Panel
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        logoutPanel.setMaximumSize(new Dimension(200, 50));
        JLabel logoutLabel = new JLabel("\u2B05 Logout");
        logoutLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        logoutPanel.add(logoutLabel);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logoutPanel);

        // Timetable Table
        String[] columns = {"PER", "TIME FROM - TO", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY"};
        String[][] data = {
                {"1", "8:30 - 9:10", "ISA260S - VA2 - 2nd Year - Thr", "ADP262S - 111 - 2nd Year - Pra", "INM262S - 111 - 2nd Year - Pra", "", ""},
                {"2", "9:15 - 9:55", "", "", "", "", ""},
                {"3", "10:00 - 10:40", "", "", "", "", ""},
                {"4", "10:45 - 11:25", "", "", "", "", ""},
                {"5", "11:30 - 12:10", "", "", "", "", ""},
                {"6", "12:15 - 12:55", "", "", "", "", ""},
                {"", "13:00 - 13:45", "L", "U", "N", "C", "H"},
                {"7", "13:45 - 14:25", "", "", "", "", ""},
                {"8", "14:30 - 15:10", "", "", "", "", ""},
                {"9", "15:15 - 15:55", "", "", "", "", "ISA260S - VA2 - 2nd Year - Pra"},
                {"10", "16:00 - 16:40", "", "", "", "", ""},
                {"11", "16:45 - 17:25", "", "", "", "", ""},
                {"12", "17:30 - 18:55", "", "", "", "", ""}
        };

        JTable table = new JTable(new DefaultTableModel(data, columns)) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table.setRowHeight(40);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(230, 230, 250));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);

        // Title Panel
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Weekly Timetable");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titlePanel.add(titleLabel);

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(titlePanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        // Final Layout
        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf");
        }

        SwingUtilities.invokeLater(() -> new TimetableGUI().setVisible(true));
    }
}