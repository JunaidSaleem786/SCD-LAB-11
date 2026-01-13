package cs;
//pull operation test
//merge operation test
import javax.swing.*;
import java.awt.*;

// Implemented Runnable to apply Multi-threading concept
public class CuralogicSystem extends JFrame implements Runnable {

    private Image backgroundImage;
    private Thread t; // Thread object to manage the splash screen lifecycle

    public CuralogicSystem() {
        setTitle("Curalogic System");

        // ✅ Load background image once
        backgroundImage = new ImageIcon("src/cs/img1.jpg").getImage();

        // ✅ Set content pane to scalable background panel
        setContentPane(new BackgroundPanel());
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ✅ Load scaled doctor icons
        JLabel leftIcon = new JLabel(resizeIcon("src/cs/dricon.png", 150, 150));
        JLabel rightIcon = new JLabel(resizeIcon("src/cs/dricon.png", 150, 150));

        // ✅ Top panel layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(leftIcon, BorderLayout.WEST);
        topPanel.add(rightIcon, BorderLayout.EAST);

        // ✅ Title section
        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        JLabel title1 = new JLabel("Curalogic", SwingConstants.CENTER);
        title1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 48));
        title1.setForeground(Color.RED);
        JLabel title2 = new JLabel("System", SwingConstants.CENTER);
        title2.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 48));
        title2.setForeground(Color.RED);
        titlePanel.add(title1);
        titlePanel.add(title2);

        topPanel.add(titlePanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // ✅ Set default size and center it
        setSize(1000, 600); // normal size by default
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(dim.width / 2 - getWidth() / 2, dim.height / 2 - getHeight() / 2);

        // ✅ Enable resizing and show the frame
        setResizable(true);
        setVisible(true);

        // ✅ Optional: connect to DB
        try {
            connection conn = new connection();
            conn.createConnection();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Database Connection Failed: " + ex.getMessage());
        }

        // --- MULTI-THREADING IMPLEMENTATION ---
        // We initialize the thread and start it. This calls the run() method.
        t = new Thread(this);
        t.start();
    }

    // This method runs on a separate thread
    @Override
    public void run() {
        try {
            // ✅ Thread Sleep Concept: Delay for 3 seconds without freezing the UI
            Thread.sleep(3000);
            
            // After sleep, switch to the Login screen
            this.setVisible(false);
            new Login().setVisible(true);
            this.dispose(); // Destroys the splash screen to free resources
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // ✅ Method to resize image icons
    private ImageIcon resizeIcon(String path, int width, int height) {
        Image img = new ImageIcon(path).getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    // ✅ Custom panel to auto-resize background image
    class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public static void main(String[] args) {
        new CuralogicSystem(); // start app
    }
}
