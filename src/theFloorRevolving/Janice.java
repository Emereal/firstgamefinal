package theFloorRevolving;

import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;

public class Janice extends NPC {
	
	private boolean first;
	private boolean q1;
	private boolean q2;
	private boolean q3;
	private boolean nomore;
	private boolean spare;
	private int ch2;
	
	public Janice(){
		super("Janice");
		spare = false;
		first = true;
		nomore = false;
		q1 = false;
		q2 = false;
		q3 = false;
		ch2 = 0;
	}
	
	@Override
	public void talk() {
		if (first) {
			say("\nHey there, Kai. Everyone's in a bit of a frenzy because every time\n someone goes to find the big man, they don't come back down. Maybe\n they're just skipping work instead?\n Anyways, What do you want?\n");
			String[] opt = {
				"Kai?",
				"Where is the bathroom?",
				"Is Todd our boss?",
			};
			int ch = getResponse(opt);
			switch(ch) {
				case 1:
					say("\nYeah, your name is Kai... are you messing with me? I know we don't talk\n much, but I at least know your name.");
					q1 = true;
					break;
				case 2:
					say("\nThe bathroom? Are you serious? Well, it should be right upstairs."); // after: "\nOh, you don't have your key? Well lucky for you, I have one right here...\n I'll give it to you, but remember, most other people might want\n something in return. Good luck Kai~"
					q2 = true;
//					spare = true;
//					Game.inventory.put("sparekey", new Item("Spare Key"));
//					q2 = true;
					break;
				case 3:
					say("Alright, I know you live under a rock, but I didn't think you'd ask\n something like that! Okay, I'll play along, Todd is our boss.\n Even if he's pretty stingy and rude, he usually always has our backs.");
					q3 = true;
					break;
			}
			first = false;
		} else {
			if (q1&&q2&&spare&&q3) {
				say("\nI hope you find what you're looking for!!");
				nomore=true;
			} else {
				say("\nDid you need anything else, Kai?");
				if (q2) {
					String[] opt = {
							"Kai?",
							"The door to the next floor is locked.",
							"Is Todd our boss?",
						};
					int ch = getResponse(opt);
					ch2 = ch;
				} else {
					String[] opt = {
							"Kai?",
							"Where is the bathroom?",
							"Is Todd our boss?",
					};
					int ch = getResponse(opt);
					ch2 = ch;
				}
				if (nomore==false) {
					switch(ch2) {
					case 1:
						say("\nYeah, your name is Kai... are you messing with me? I know we don't talk\n much, but I at least know your name.");
						q1 = true;
						break;
					case 2:
						if (q2&&spare) {
							say("\nWell you have the key, don't you? Try and use it on the door!!");
						} else if (q2) {
							say("\nOh, you don't have your key? Well lucky for you, I have one right here...\n I'll give it to you, but remember, most other people might want\n something in return. Good luck Kai~");
							spare = true;
							Game.inventory.put("sparekey", new SpareKey());
							CozyAdventureGUI.updItems("Spare Key", true);
							CozyAdventureGUI.addStory("\nYou've gotten a Spare Key!!!");
						} else {
							say("\nThe bathroom? Are you serious? Well, it should be right upstairs.");
							q2 = true;
						}
						break;
					case 3:
						say("Alright, I know you live under a rock, but I didn't think you'd ask\n something like that! Okay, I'll play along, Todd is our boss.\n Even if he's pretty stingy and rude, he usually always has our backs.");
						q3 = true;
						break;
					default:
						say("What was that, Kai?");
					}
				} 
			}
		}
	}
	
	

}
