import java.awt.*;
import java.io.File;
import javax.swing.*;

public class RadioButtonDemo extends JFrame {

    private static final String IMAGE_DIR = "C:\\Users\\ERIC\\Desktop\\RadioButtonDemo\\images";
    private static final String[] PETS = {"Bird", "Cat", "Dog", "Rabbit", "Pig"};

    private JLabel imageLabel;

    public RadioButtonDemo() {
        // Frame setup
        super("RadioButtonDemo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 360);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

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

            // Keep reference to Pig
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

        // Select Pig by default
        if (pigButton != null) {
            pigButton.setSelected(true);
            updateImage("Pig");
        }
    }

    /**
     Loads and scales the image for the given pet and tries common extensions: .jpg, .jpeg, .png, .gif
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
            // Scale image to fit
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
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {

        }

        SwingUtilities.invokeLater(() -> {
            new RadioButtonDemo().setVisible(true);
        });
    }
}