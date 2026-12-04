package theFloorRevolving;


import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import javax.sound.sampled.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;

public class CozyAdventureGUI extends JFrame {
	
	private static Room curr = Game.room;
	private AudioPlayer bgMusic = new AudioPlayer();

    private static final Color DARK_BROWN = //this is really just dark purple I got too lazy to mass change the variable
            new Color(55, 19, 97);
    private static final Color CREAM = //this is really just lavender I got too lazy to mass change the variable
            new Color(250, 233, 255);
    private static final Color LIGHT_TAN = //this is really just light purple I got too lazy to mass change the variable
            new Color(207, 173, 224);
    
    private static JPanel sidebar;
    
    private final static JTextArea storyText = new JTextArea();
    private final JTextField commandField = new JTextField();

    protected static JLabel locationValue =
            new JLabel(curr.getName());
    
    public boolean jevil = false;

    // - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -
    
    public CozyAdventureGUI() {
        setTitle("The World Revolving");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setMinimumSize(new Dimension(700, 500));
        setLocationRelativeTo(null);

        // Main background: a repeating checkered pattern
        CheckerboardPanel background = new CheckerboardPanel();
        background.setLayout(new BorderLayout(8, 8));
        background.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(background);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK_BROWN);
        header.setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel title = new JLabel("The World Revolving");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(CREAM);

        JLabel subtitle = new JLabel("You really need to pee...");
        subtitle.setFont(new Font("Serif", Font.ITALIC, 14));
        subtitle.setForeground(LIGHT_TAN);

        JPanel headingText = new JPanel();
        headingText.setLayout(new BoxLayout(
                headingText, BoxLayout.Y_AXIS));
        headingText.setOpaque(false);
        headingText.add(title);
        headingText.add(Box.createVerticalStrut(4));
        headingText.add(subtitle);

        header.add(headingText, BorderLayout.CENTER);

        // Story panel
        JPanel storyPanel = new JPanel(new BorderLayout(0, 8));
        storyPanel.setBackground(CREAM);
        storyPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_BROWN, 2),
                new EmptyBorder(12, 12, 12, 12)));

        JLabel storyHeading = new JLabel("YOUR PROGRESS");
        storyHeading.setFont(
                new Font("SansSerif", Font.BOLD, 18));
        storyHeading.setForeground(DARK_BROWN);

        storyText.setEditable(false);
        storyText.setLineWrap(true);
        storyText.setWrapStyleWord(true);
        storyText.setFont(new Font("Serif", Font.PLAIN, 20));
        storyText.setForeground(DARK_BROWN);
        storyText.setBackground(CREAM);
        storyText.setMargin(new Insets(8, 4, 8, 4));

        JScrollPane scrollPane = new JScrollPane(storyText);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(CREAM);

        storyPanel.add(storyHeading, BorderLayout.NORTH);
        storyPanel.add(scrollPane, BorderLayout.CENTER);

        // Side panel: location and inventory
        sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(
                sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(CREAM);
        sidebar.setPreferredSize(new Dimension(180, 200));
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_BROWN, 2),
                new EmptyBorder(14, 12, 14, 12)));

        JLabel locationHeading = makeHeading("LOCATION");
        JLabel inventoryHeading = makeHeading("INVENTORY ");

        locationValue.setFont(new Font("Serif", Font.PLAIN, 16));
        locationValue.setForeground(DARK_BROWN);

        sidebar.add(locationHeading);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(locationValue);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(new JSeparator());
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(inventoryHeading);
        sidebar.add(Box.createVerticalStrut(8));
//        sidebar.add(inventoryValue);
//        sidebar.add(Box.createVerticalGlue());

        JPanel mainArea = new JPanel(new BorderLayout(8, 0));
        mainArea.setOpaque(false);
        mainArea.add(storyPanel, BorderLayout.CENTER);
        mainArea.add(sidebar, BorderLayout.EAST);

        // Click choices
        JPanel choices = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 8, 4));
        choices.setOpaque(false);

//        choices.add(makeButton("Look Around", "look"));
//        choices.add(makeButton("Take Lantern", "take lantern"));
//        choices.add(makeButton("Enter Cottage", "enter cottage"));
//       choices.add(makeButton("Inventory", "inventory"));

        // Text command input
        JPanel commandPanel = new JPanel(new BorderLayout(8, 0));
        commandPanel.setOpaque(false);
        commandPanel.setBorder(new EmptyBorder(6, 0, 0, 0));

        JLabel commandLabel = new JLabel("Your action:");
        commandLabel.setForeground(DARK_BROWN);
        commandLabel.setFont(
                new Font("SansSerif", Font.BOLD, 13));

        commandField.setFont(new Font("Serif", Font.PLAIN, 16));
        commandField.setBackground(CREAM);
        commandField.setForeground(DARK_BROWN);
        commandField.addActionListener(e -> submitCommand());

        JButton sendButton = Game.makeButton("Go", "");
        sendButton.addActionListener(e -> submitCommand());

        commandPanel.add(commandLabel, BorderLayout.WEST);
        commandPanel.add(commandField, BorderLayout.CENTER);
        commandPanel.add(sendButton, BorderLayout.EAST);

        JPanel bottomArea = new JPanel(new BorderLayout());
        bottomArea.setOpaque(false);
        bottomArea.add(choices, BorderLayout.NORTH);
        bottomArea.add(commandPanel, BorderLayout.SOUTH);

        background.add(header, BorderLayout.NORTH);
        background.add(mainArea, BorderLayout.CENTER);
        background.add(bottomArea, BorderLayout.SOUTH);
        
        // Opening passage
        addStoryDtl(curr.getName()+"\n"+curr.getDesc()+"\n\nWhat would you like to do?\n");
        bgMusic.playSong("twrbgmusic.wav");
    }
    
    // EDIT EVERYTHING BELOW HERE ------------------------------------------------------------------------------------------

    // A small heading for the side panel
    private JLabel makeHeading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(DARK_BROWN);
        return label;
    }
    
    public static void updLoc(String loc) {
    	locationValue.setText(loc);
    }
    
    public static void updItems(String item, boolean bool) {
    	JLabel lbl = new JLabel("");
    	if (bool) {
    		lbl.setFont(new Font("Serif", Font.PLAIN, 15));
    		lbl.setForeground(DARK_BROWN);
    		sidebar.add(lbl);
    		if (lbl.getText().equals(""))
    			lbl.setText(item);
    		else
    			lbl.setText(lbl.getText()+", "+item);
    		sidebar.add(Box.createVerticalStrut(8));
    	} else {
    		JLabel label = null;
    		boolean doo = false;
    		for (int i=0;i<sidebar.getComponentCount()-1;i++) {
    			if (sidebar.getComponent(i) instanceof JLabel) {
    				label = (JLabel) sidebar.getComponent(i);
    				if (item.equals(label.getText()))
    					doo = true;
    			}
    		}
    		sidebar.remove(label);
    	}
    }

    // Reads the player's typed command
    private void submitCommand() {
        String command = commandField.getText().trim();

        if (!command.isEmpty()) {
            commandField.setText("");
            Game.runGameGUI(command);
        }
    }
    
 // insert handlecommand here if game doesn't run


    // Appends new text and scrolls to the latest passage
    public static void addStory(String text) {
        storyText.append(text + "\n");
        storyText.setCaretPosition(
                storyText.getDocument().getLength());
    }
    
//    public static void addStoryDtl(String text) {
//    	char[] txt = text.toCharArray();
//    	for (char c:txt)
//    		try {
//    			storyText.setText(Character.toString(c));
//    			Thread.sleep(50);
//    		} catch (Exception e) {
//    			e.printStackTrace();
//    		}
//        storyText.setCaretPosition(
//                storyText.getDocument().getLength());
//    }
    private static class Typewriter extends Thread {

    	public String text;
    	
    	public void run() {
    		char[] txt = text.toCharArray();
        	for (char c:txt)
        		try {
        			storyText.append(Character.toString(c));
        			Thread.sleep(10);
        		} catch (Exception e) {
        			e.printStackTrace();
        		}
            storyText.setCaretPosition(
                    storyText.getDocument().getLength());
    	}
    	
    }
    
    private static class Hold extends Thread {
    	
    	public void run(boolean b) {
    		if (b)
				try {
					Thread.sleep(200);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			else
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
    	}
    	
    }
    
    public static void addStoryDtl(String text) {
    	Typewriter tw = new Typewriter();
    	tw.text = text;
    	tw.start();
    }
    
//    public static void runSong() {
//    	AudioPlayer song = new AudioPlayer();
//    	song.playSong("bombermanbg.wav");
//    }
    
    public static void stopSong() {
    	AudioPlayer.stop();
    }
    
    public static void Wait(String choice) {
    	if (choice.toLowerCase().equals("long")) {
    		Hold w = new Hold();
    		w.run(true);
    	} else {
    		Hold w = new Hold();
    		w.run(false);
    	}
    }
  

    // Draws the repeating checkered background
    private static class CheckerboardPanel extends JPanel {
        private static final int TILE_SIZE = 24;

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            for (int y = 0; y < getHeight(); y += TILE_SIZE) {
                for (int x = 0; x < getWidth(); x += TILE_SIZE) {
                    boolean alternate =
                            ((x / TILE_SIZE) + (y / TILE_SIZE)) % 2 == 0;

                    g2.setColor(alternate ? CREAM : LIGHT_TAN);
                    g2.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }
            }

            g2.dispose();
        }
    }

    // Start the application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CozyAdventureGUI game = new CozyAdventureGUI();
            game.setVisible(true);
        });
    }
}

