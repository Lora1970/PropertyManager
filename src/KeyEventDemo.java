import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class KeyEventDemo extends Frame {
    private TextField tfInput;
    private TextArea taDisplay;

    public KeyEventDemo(){
        setLayout(new FlowLayout());
        add(new Label("Enter Text: "));
        tfInput = new TextField(10);
        add(tfInput);
        taDisplay = new TextArea(5, 40);
        add(taDisplay);

        tfInput.addKeyListener(new MyKeyListener());
        addWindowListener(new MyWindowListener());

        setTitle("KeyEvent Demo");
        setSize(400, 200);
        setVisible(true);
    }
    public static void main(String[] args){
        new KeyEventDemo();
    }
    private class MyKeyListener implements KeyListener {

        @Override
        public void keyTyped(KeyEvent evt) {
            taDisplay.append("Вие въведохте " + evt.getKeyChar() + "\n");
        }

        @Override
        public void keyPressed(KeyEvent evt) {

        }

        @Override
        public void keyReleased(KeyEvent evt) {

        }
    }

        private class MyWindowListener implements WindowListener {

            @Override
            public void windowClosing(WindowEvent evt) {
                System.exit(0);
            }


            @Override
            public void windowOpened(WindowEvent evt) {
            }

            @Override
            public void windowClosed(WindowEvent evt) {
            }

            @Override
            public void windowIconified(WindowEvent evt) {
                System.out.println("Прозорец иконизиран");
            }

            @Override
            public void windowDeiconified(WindowEvent evt) {
                System.out.println("Прозорец деиконизиран");
            }

            @Override
            public void windowActivated(WindowEvent evt) {
                System.out.println("Прозорец активиран");
            }

            @Override
            public void windowDeactivated(WindowEvent evt) {
                System.out.println("Прозорец деактивиран");
            }
    }
}
