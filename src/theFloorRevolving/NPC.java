package theFloorRevolving;

import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class NPC { //first npc in 1b will have you play rock paper scissors for office keys, second in 1c will ask for lunch for the next floor,
	//               third npc in cafeteria will make you clean the tables around the building for a free lunch, and last in 1d must be slain with
	private String name; // the JevilScythe in your cubicle or convinced to leave with the Ralsei plushie after talking to him once.
	private String user;
	
	public NPC(String n) {
		name = n;
		user = "Kai";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String getUser() {
		return user;
	}
	
	public void setUser(String u) {
		user = u;
	}
	
	public void say(String dia) {
		CozyAdventureGUI.addStory("\n"+name.toUpperCase()+"\n"+dia);
	}
	
	public void talk() {
		CozyAdventureGUI.addStoryDtl("\nYou can't talk to "+name+".");
	}
	
	public void give(Item tem) {
		CozyAdventureGUI.addStoryDtl("\nDespite the generous offer, it seems "+name+" does not\n want your "+tem.getName()+".");
	}
	
	public int getResponse(String[] opt) {
		int ch = 0;
		for (int i=0;i<opt.length;i++) {
			CozyAdventureGUI.addStory((i+1)+") "+opt[i]);
		}
		String choice = JOptionPane.showInputDialog(null, "Choose an option: ");
		ch = Integer.valueOf(choice);
		return ch;
	}
	
	public String charResponse(String[] opt) {
		int ch = 0;
		for (int i=0;i<opt.length;i++) {
			CozyAdventureGUI.addStory((char)(i+65)+") "+opt[i]);
		}
		String choice = JOptionPane.showInputDialog(null, "Choose an option: ");
		return choice;
	}

}
