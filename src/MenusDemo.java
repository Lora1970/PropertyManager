import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.MalformedURLException;
import java.net.URL;

public class MenusDemo extends JPanel {
    JScrollPane scrollPane;
    JPopupMenu popup;

    public MenusDemo() {
        super();

        popup = new JPopupMenu();
        JMenuItem menuItem = new JMenuItem("A popup menu item");
        menuItem.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(scrollPane, "A popup menu item");
            }

        });
        popup.add(menuItem);

        menuItem = new JMenuItem("Another popup menu item");
        menuItem.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(scrollPane,
                                              "Another popup menu item");
            }

        });
        popup.add(menuItem);

        MouseListener popupListener = new PopupListener();
        addMouseListener(popupListener);

        scrollPane = new JScrollPane();

        add(scrollPane);
    }


    private static void createAndShowGUI() throws MalformedURLException {

        JFrame frame = new JFrame("Menus Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MenusDemo newContentPane = new MenusDemo();

        newContentPane.setOpaque(true);
        frame.setContentPane(newContentPane);

        JMenuBar menuBar;
        JMenu menu, submenu;
        JMenuItem menuItem;

        menuBar = new JMenuBar();

        menu = new JMenu("A Menu");
        menu.setMnemonic(KeyEvent.VK_E);
        menuBar.add(menu);


        menuItem = new JMenuItem("A text-only menu item", KeyEvent.VK_T);
        menu.add(menuItem);

        menuItem = new JMenuItem("Both text and icon",
                                 new ImageIcon(new URL("https://nid.unwe.bg/img/yes.png")));
        menuItem.setMnemonic(KeyEvent.VK_B);
        menu.add(menuItem);

        menu.addSeparator();
        submenu = new JMenu("A submenu");
        submenu.setMnemonic(KeyEvent.VK_P);

        menuItem = new JMenuItem("An item in the submenu");
        submenu.add(menuItem);

        menuItem = new JMenuItem("Another item");
        submenu.add(menuItem);
        menu.add(submenu);

        menu = new JMenu("Another Menu");
        menu.setMnemonic(KeyEvent.VK_D);

        menuItem = new JMenuItem("An item in the another menu");
        menu.add(menuItem);

        menuBar.add(menu);

        frame.setJMenuBar(menuBar);

        frame.pack();
        frame.setSize(500, 200);
        frame.setVisible(true);
    }

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    createAndShowGUI();
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private class PopupListener extends MouseAdapter {

        public void mousePressed(MouseEvent e) {
            showPopup(e);
        }

        public void mouseReleased(MouseEvent e) {
            showPopup(e);
        }

        private void showPopup(MouseEvent e) {
            if (e.isPopupTrigger()) {
                popup.show(e.getComponent(), e.getX(), e.getY());
            }
        }
    }
}
