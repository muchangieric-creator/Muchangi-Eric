import java.awt.*;
import java.io.File;
import javax.swing.*;

/**
 * RadioButtonDemo Assignment
 * Displays a pet image based on the selected radio button
 * and shows a message box with the selection.
 */
public class RadioButtonDemo extends JFrame {

    // Base directory for pet images
    private static final String IMAGE_DIR = "C:\\Users\\ERIC\\Desktop\\RadioButtonDemo\\images";
    private static final String[] PETS = {"Bird", "Cat", "Dog", "Rabbit", "Pig"};

    private JLabel imageLabel;

    public RadioButtonDemo() {
        // Frame setup
        super("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 360);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout(10, 10));

        // --- Left Panel: Radio Buttons ---
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 10));

        ButtonGroup group = new ButtonGroup();
        JRadioButton pigButton = null;

        for (String pet : PETS) {
            JRadioButton radio = new JRadioButton(pet);
            radio.setActionCommand(pet);
            radio.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            
            // Action: update image + show message box
            radio.addActionListener(e -> {
                String selected = e.getActionCommand();
                updateImage(selected);
                JOptionPane.showMessageDialog(
                    RadioButtonDemo.this,
                    "You selected: " + selected,
                    "Pet Selection",
                    JOptionPane.INFORMATION_MESSAGE
                );
            });

            group.add(radio);
            radioPanel.add(radio);
            radioPanel.add(Box.createVerticalStrut(8));

            // Keep reference to Pig so we can select it by default
            if (pet.equals("Pig")) {
                pigButton = radio;
            }
        }

        // --- Right Panel: Image Display ---
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 25));
        
        imageLabel = new JLabel("No image loaded", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(280, 280));
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        // Add panels to frame
        add(radioPanel, BorderLayout.WEST);
        add(imagePanel, BorderLayout.CENTER);

        // Select Pig by default (as shown in the assignment screenshot)
        if (pigButton != null) {
            pigButton.setSelected(true);
            updateImage("Pig");
        }
    }

    /**
     * Loads and scales the image for the given pet.
     * Tries common extensions: .jpg, .jpeg, .png, .gif
     */
    private void updateImage(String petName) {
        String[] extensions = {".jpg", ".jpeg", ".png", ".gif"};
        ImageIcon icon = null;
        String triedPaths = "";

        for (String ext : extensions) {
            String path = IMAGE_DIR + "\\" + petName.toLowerCase() + ext;
            triedPaths += path + "\n";
            File file = new File(path);
            if (file.exists()) {
                icon = new ImageIcon(path);
                break;
            }
        }

        if (icon != null) {
            // Scale image to fit the label while keeping aspect ratio
            Image img = icon.getImage();
            Image scaled = img.getScaledInstance(250, 250, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText(null);
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("<html><center>Image not found.<br><br>"
                + "Expected file:<br>"
                + IMAGE_DIR + "\\" + petName.toLowerCase() + ".jpg<br><br>"
                + "(Also tried .jpeg, .png, .gif)</center></html>");
        }
    }

    public static void main(String[] args) {
        // Use native Windows look and feel for the closest match to the screenshot
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fallback to default look and feel
        }

        SwingUtilities.invokeLater(() -> {
            new RadioButtonDemo().setVisible(true);
        });
    }
}