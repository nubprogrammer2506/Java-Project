import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class WelcomePage extends JFrame {
    private BufferedImage logo;

    public WelcomePage() {
        setTitle("Welcome - Cab Booking System");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Load MIT logo
        try {
            logo = ImageIO.read(new File("MIT logo.jpg.jpeg"));
        } catch (Exception e) {
            System.err.println("Error loading logo: " + e.getMessage());
        }

        // Create main panel with custom painting
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw gradient background
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(240, 248, 255),
                    0, getHeight(), new Color(200, 220, 240)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        // Logo Panel
        JPanel logoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (logo != null) {
                    // Scale logo to fit
                    int size = 150;
                    int x = (getWidth() - size) / 2;
                    int y = 10;
                    g.drawImage(logo, x, y, size, size, this);
                }
            }
        };
        logoPanel.setPreferredSize(new Dimension(600, 180));
        logoPanel.setOpaque(false);

        // Title
        JLabel titleLabel = new JLabel("Cab Booking System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setForeground(new Color(0, 51, 102));

        // Divider
        JSeparator separator1 = new JSeparator();
        separator1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        separator1.setForeground(new Color(70, 130, 180));

        // Student Info Panel
        JPanel studentPanel = new JPanel();
        studentPanel.setLayout(new BoxLayout(studentPanel, BoxLayout.Y_AXIS));
        studentPanel.setOpaque(false);
        studentPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel studentLabel = new JLabel("Student Name");
        studentLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        studentLabel.setForeground(new Color(100, 100, 100));
        studentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel studentName = new JLabel("Mayuresh Rekhate");
        studentName.setFont(new Font("Arial", Font.BOLD, 20));
        studentName.setAlignmentX(Component.CENTER_ALIGNMENT);
        studentName.setForeground(new Color(0, 51, 102));

        studentPanel.add(studentLabel);
        studentPanel.add(Box.createVerticalStrut(5));
        studentPanel.add(studentName);

        // Divider
        JSeparator separator2 = new JSeparator();
        separator2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        separator2.setForeground(new Color(70, 130, 180));

        // Guide Info Panel
        JPanel guidePanel = new JPanel();
        guidePanel.setLayout(new BoxLayout(guidePanel, BoxLayout.Y_AXIS));
        guidePanel.setOpaque(false);
        guidePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel guideLabel = new JLabel("Guide");
        guideLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        guideLabel.setForeground(new Color(100, 100, 100));
        guideLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel guideName = new JLabel("Dr. Vijay Kumar Mantri");
        guideName.setFont(new Font("Arial", Font.BOLD, 20));
        guideName.setAlignmentX(Component.CENTER_ALIGNMENT);
        guideName.setForeground(new Color(0, 51, 102));

        guidePanel.add(guideLabel);
        guidePanel.add(Box.createVerticalStrut(5));
        guidePanel.add(guideName);

        // Continue Button
        JButton continueButton = new JButton("Continue to Booking");
        continueButton.setFont(new Font("Arial", Font.BOLD, 14));
        continueButton.setBackground(new Color(76, 175, 80));
        continueButton.setForeground(Color.WHITE);
        continueButton.setFocusPainted(false);
        continueButton.setPreferredSize(new Dimension(200, 40));
        continueButton.setMaximumSize(new Dimension(200, 40));
        continueButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        continueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openBookingSystem();
            }
        });

        // Add components
        mainPanel.add(logoPanel);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(separator1);
        mainPanel.add(studentPanel);
        mainPanel.add(separator2);
        mainPanel.add(guidePanel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(continueButton);
        mainPanel.add(Box.createVerticalGlue());

        add(mainPanel);
        setVisible(true);
    }

    private void openBookingSystem() {
        // Close welcome page
        this.dispose();

        // Open booking system
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();

            // Close database connection on application exit
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                DatabaseConnection.closeConnection();
            }));
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new WelcomePage();
        });
    }
}
