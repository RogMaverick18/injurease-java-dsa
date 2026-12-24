import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.*;
import javax.swing.border.Border;

public class Welcome 
{
    public static void main(String args[]) 
    {
        ImageIcon img = new ImageIcon("logo_icon.jpg");
        ImageIcon img1 = new ImageIcon("logo_chethana-1.jpg");
        Image oImg = img1.getImage();
        Image rImg = oImg.getScaledInstance(150, 120, Image.SCALE_SMOOTH); // Width: 200, Height: 150
        ImageIcon rIcn = new ImageIcon(rImg);
        
        Border brd = BorderFactory.createLineBorder(new Color(0,0,0), 6);
        JLabel lb = new JLabel(rIcn);
        lb.setText("Welcome to InjurEase: by Chethana ASEB");
        lb.setPreferredSize(new Dimension(1500, 1200));
        lb.setHorizontalTextPosition(JLabel.LEFT);
        lb.setVerticalTextPosition(JLabel.CENTER);
        lb.setIconTextGap(1);
        lb.setForeground(new Color(245, 245, 220));
        lb.setFont(new Font("Times New Roman", Font.BOLD, 30));
        lb.setBorder(brd);
        lb.setVerticalAlignment(JLabel.TOP);
        lb.setHorizontalAlignment(JLabel.CENTER);
        
        JButton mButton = new JButton("Manager");
        mButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
        mButton.setPreferredSize(new Dimension(200, 50));
        
        JButton pButton = new JButton("Physiotherapist");
        pButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pButton.setPreferredSize(new Dimension(200, 50));
        
        JFrame fr = new JFrame();
        fr.setTitle("Welcome Portal");
        fr.setSize(800, 500);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setResizable(true);
        fr.setIconImage(img.getImage()); 
        fr.getContentPane().setBackground(new Color(66, 66, 66));
        fr.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(20, 20, 20, 20);
        fr.add(lb, gbc);
        
        gbc.gridy = 1;
        fr.add(mButton, gbc);
        
        gbc.gridy = 2;
        fr.add(pButton, gbc);
        
        mButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                showLoginDialog("Manager Login", "man", "1");
            }
        });
        
        pButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showLoginDialog("Physiotherapist Login", "physio", "2");
            }
        });
        
        fr.setVisible(true);
    }

    private static void showLoginDialog(String title, String correctPassword, String choice) {
        JTextField nameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        
        int result = JOptionPane.showConfirmDialog(null, panel, title, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            String password = new String(passwordField.getPassword());
            
            if (password.equals(correctPassword)) {
                System.out.println("Login successful. Name: " + name + ", Password: ******");
                launchApp(choice);
            } else {
                JOptionPane.showMessageDialog(null, "Enter the right password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void launchApp(String choice) {
        try {
            String command = "java -cp . InjurEase " + choice;
            
            ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", "start", "cmd.exe", "/k", command);
            builder.start();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}