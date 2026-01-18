import java.awt.*;
import javax.swing.*;

class StartMenu extends JFrame{
    public static void main(String[] args) {
        //menu
        JFrame menu = new JFrame("Start Menu");
        menu.setSize(800, 800);
        menu.setLayout(new BorderLayout(10, 10));

        //title
        JLabel title = new JLabel("Choose game mode", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        menu.add(title, BorderLayout.NORTH);

        //buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JButton playerVsplayer = new JButton("Player vs Player");
        JButton playerVscomputer = new JButton("Player vs Computer");

        //button color
        playerVsplayer.setBackground(new Color(50, 205, 50));
        playerVscomputer.setBackground(new Color(70, 130, 180));
        
        //button dimensions
        playerVsplayer.setPreferredSize(new Dimension(200, 50));
        playerVscomputer.setPreferredSize(new Dimension(200, 50));

        buttonPanel.add(playerVsplayer);
        buttonPanel.add(playerVscomputer);
        menu.add(buttonPanel);

        menu.setVisible(true);
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        playerVsplayer.addActionListener(e -> {
            menu.dispose();
            new GUI(true);
        });

        playerVscomputer.addActionListener(e -> {
            menu.dispose();
            new GUI(false);;
        });

    }
}