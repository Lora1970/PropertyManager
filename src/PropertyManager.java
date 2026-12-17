import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class PropertyManager {
    JScrollPane scrollPane;
    JTable table;
    String connectionUrl =
            "jdbc:sqlserver://WINDOWS11\\SQLEXPRESS:61711;"
            + "DatabaseName=Realestate;encrypt=true;"
            + "trustServerCertificate=true;user=JavaUser;password=Javapass123";

    public JMenuBar createMenuBar() {
        JMenuBar menuBar;
        JMenu menu;
        JMenuItem menuItem;

        menuBar = new JMenuBar();

        menu = new JMenu("File");
        menu.setMnemonic(KeyEvent.VK_F);

        menuItem = new JMenuItem("Exit", KeyEvent.VK_X);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        menu = new JMenu("Data");
        menu.setMnemonic(KeyEvent.VK_D);

        menuItem = new JMenuItem("Create new", KeyEvent.VK_N);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNew();
            }
        });
        menu.add(menuItem);

        menuItem = new JMenuItem("Delete row", KeyEvent.VK_D);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRow();
            }
        });
        menu.add(menuItem);

        menuItem = new JMenuItem("Refresh table", KeyEvent.VK_R);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
        menu.add(menuItem);
        menu.addSeparator();

        menuItem = new JMenuItem("About", KeyEvent.VK_A);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAbout();
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        return menuBar;
    }

    private void createNew() {

        final JFrame frame = new JFrame("Create new");

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel contentPane = new JPanel(new FlowLayout());

        contentPane.add(new JLabel("ID"));
        final JTextField tfId = new JTextField(4);
        contentPane.add(tfId);

        contentPane.add(new JLabel("Address"));
        final JTextField tfAddress = new JTextField(20);
        contentPane.add(tfAddress);

        contentPane.add(new JLabel("Type"));
        final JTextField tfType = new JTextField(12);
        contentPane.add(tfType);

        contentPane.add(new JLabel("Price"));
        final JTextField tfPrice = new JTextField(8);
        contentPane.add(tfPrice);

        contentPane.add(new JLabel("Area"));
        final JTextField tfArea = new JTextField(4);
        contentPane.add(tfArea);

        JButton bInsert = new JButton("Добави");
        bInsert.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    boolean ok = insertData(
                            Integer.parseInt(tfId.getText().trim()),
                            tfAddress.getText(),
                            tfType.getText(),
                            Double.parseDouble(tfPrice.getText().trim()),
                            Integer.parseInt(tfArea.getText().trim()));
                    if (ok) {
                        refreshTable();
                        frame.dispose();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                                                  "ID и Area трябва да са цели числа, а Price - число.");
                }
            }
        });
        contentPane.add(bInsert);
        frame.add(contentPane);

        frame.pack();

        frame.setVisible(true);
    }

    private void refreshTable() {
        table.setModel(selectData());
    }
    private void showAbout() {
        JOptionPane.showMessageDialog(scrollPane,
                                      "Данни:\n\n"
                                      + "Имена: Лора Попова\n"
                                      + "Факултетен номер: 24180020 \n"
                                      + "Име на тема: Property Manager",
                                      "About",
                                      JOptionPane.INFORMATION_MESSAGE);
    }

    private void deleteRow() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(scrollPane, "Моля, изберете ред от таблицата.");
            return;
        }

        int modelRow = table.convertRowIndexToModel(viewRow);
        int id = Integer.parseInt(table.getModel().getValueAt(modelRow, 0).toString());

        int answer = JOptionPane.showConfirmDialog(scrollPane,
                                                   "Да се изтрие ли имот с ID " + id + "?", "Потвърждение",
                                                   JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        String sqlDelete = "delete from properties where id=?";
        try (
                Connection conn = DriverManager.getConnection(connectionUrl);
                PreparedStatement pstmt = conn.prepareStatement(sqlDelete);
        ) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();

            refreshTable();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }
    }

    private boolean insertData(int id, String address, String type, double price, int area) {
        String sqlInsert = "insert into properties (id, address, type, price, area)"
                           + " values (?, ?, ?, ?, ?)";
        try (
                Connection conn = DriverManager.getConnection(connectionUrl);
                PreparedStatement pstmt = conn.prepareStatement(sqlInsert);
        ) {
            pstmt.setInt(1, id);
            pstmt.setString(2, address);
            pstmt.setString(3, type);
            pstmt.setDouble(4, price);
            pstmt.setInt(5, area);

            pstmt.executeUpdate();

            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }

        return false;
    }

    private void styleTable() {
        // Шрифт и височина на редовете
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(26);

        // Цвят на линиите между клетките
        table.setGridColor(new Color(21, 40, 71));

        // Цветове на избрания ред
        table.setSelectionBackground(new Color(245, 225, 242));
        table.setSelectionForeground(Color.BLACK);

        // Заглавния ред
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setBackground(new Color(40, 90, 150));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);

        // Оцветяване на редовете и подравняване на числата надясно
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(new Color(209, 232, 237));
                    c.setForeground(Color.BLACK);
                }

                int modelCol = t.convertColumnIndexToModel(column);
                if (modelCol == 0 || modelCol == 3 || modelCol == 4) {
                    setHorizontalAlignment(RIGHT);
                } else {
                    setHorizontalAlignment(LEFT);
                }
                return c;
            }
        });
    }

    public Container createContentPane() {

        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setOpaque(true);

        table = new JTable(selectData());
        table.setPreferredScrollableViewportSize(new Dimension(600, 200));
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
        styleTable();
        scrollPane = new JScrollPane(table);

        contentPane.add(scrollPane, BorderLayout.CENTER);

        return contentPane;
    }

    private TableModel selectData() {
        Vector<Vector<String>> data = new Vector<>();

        Vector<String> columnNames = new Vector<>();
        columnNames.add("ID");
        columnNames.add("Address");
        columnNames.add("Type");
        columnNames.add("Price");
        columnNames.add("Area (m2)");

        try (
                Connection conn = DriverManager.getConnection(connectionUrl);
                Statement stmt = conn.createStatement();
        ) {
            ResultSet rset = stmt.executeQuery("select * from properties order by id");

            while (rset.next()) {
                int id = rset.getInt("id");
                String address = rset.getString("address");
                String type = rset.getString("type");
                double price = rset.getDouble("price");
                int area = rset.getInt("area");

                Vector<String> currentRow = new Vector<>();
                currentRow.add(id + "");
                currentRow.add(address);
                currentRow.add(type);
                currentRow.add(String.format("%.2f", price));
                currentRow.add(area + "");

                data.add(currentRow);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }

        return new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private static void createAndShowGUI() {

        JFrame frame = new JFrame("Property Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        PropertyManager demo = new PropertyManager();
        frame.setJMenuBar(demo.createMenuBar());
        frame.setContentPane(demo.createContentPane());

        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}