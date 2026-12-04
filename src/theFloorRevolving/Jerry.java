package theFloorRevolving;

import java.util.Random;
import java.util.random.*;

public class Jerry extends NPC {
	
	private boolean won;
	private boolean first;
	
	public Jerry() {
		super("Jerry");
		won = false;
		first = true;
	}
	
	@Override
	public void talk() {
		if (first) {
			say("\nWell hey there, Kai! Welcome to the Lair of Jerry!");
			String[] opt = {
					"Lair of Jerry?",
					"Do you have a key to Todd's office?",
				};
			int ch = getResponse(opt);
			switch(ch) {
				case 1:
					say("\nYeah! The Lair of Jerry, otherwise known as the LJ!! Cool, right?");
					String[] opt2 = {
							"Do you have a key to Todd's office?",
						};
					int ch2 = getResponse(opt2);
					switch(ch2) {
						default:
							say("\nWell, it just so happens that I have a key that fits in the\n exact keyhole as Todd's office, but I've been saving this for\n the right occasion. If you really want me to give it to you, you'll\n have to beat me in Rock Paper Scissors!\n If you want to challenge me, just talk to me when you're ready.");
							first = false;
							break;
					}
					break;
				case 2:
					say("\nWell, it just so happens that I have a key that fits in the\n exact keyhole as Todd's office, but I've been saving this for\n the right occasion. If you really want me to give it to you, you'll\n have to beat me in Rock Paper Scissors!\n If you want to challenge me, just talk to me when you're ready.");
					first = false;
					break;
				default:
					say("Wuzzat?");
					break;
			}
		} else {
			if (won) {
				say("\nWell have fun with that there key!");
			} else {
				say("\nWell hey there, Kai! Ready to run the ones?");
				String[] opt = {
						"Yes",
						"No",
					};
				String ch = charResponse(opt);
				boolean repeat = true;
				switch(ch) {
					case "A":
						while (repeat) {
							say("\nRock... Paper... Scissors...");
							Random rand = new Random();
							String[] choices = {
									"Rock",
									"Paper",
									"Scissors",
								};
							int randInt = rand.nextInt(choices.length);
							String JerryChoice = choices[randInt];
							String ch2 = charResponse(choices);
							switch(ch2) {
								case "A":
									if (JerryChoice.equals("Rock")) {
										CozyAdventureGUI.addStory("\nYou threw Rock!\n\nJerry threw Rock!");
										say("\nWoah, a tie! that was close Wanna go again?!");
										String[] opt3 = {
												"Yes",
												"No",
											};
										String ch3 = charResponse(opt3);
										if (ch3.equals("No"))
											repeat = false;
									} else if (JerryChoice.equals("Paper")) {
										CozyAdventureGUI.addStory("\nYou threw Rock!\n\nJerry threw Paper!");
										say("\nHeh, looks like I win! Better luck next time buddy!");
										repeat = false;
									} else {
										CozyAdventureGUI.addStory("\nYou threw Rock!\n\nJerry threw Scissors!");
										say("\nAw, man! You actually got me! I guess you earned this...");
										CozyAdventureGUI.addStory("\nYou obtained the Office Key!");
										Game.inventory.put("officekey", new OfficeKey());
										CozyAdventureGUI.updItems("Office Key", true);
										repeat = false;
										won = true;
									}
									break;
								case "B":
									if (JerryChoice.equals("Rock")) {
										CozyAdventureGUI.addStory("\nYou threw Paper!\n\nJerry threw Rock!");
										say("\nAw, man! You actually got me! I guess you earned this...");
										CozyAdventureGUI.addStory("\nYou obtained the Office Key!");
										Game.inventory.put("officekey", new OfficeKey());
										CozyAdventureGUI.updItems("Office Key", true);
										repeat = false;
										won = true;
									} else if (JerryChoice.equals("Paper")) {
										CozyAdventureGUI.addStory("\nYou threw Paper!\n\nJerry threw Paper!");
										say("\nWoah, a tie! that was close Wanna go again?!");
										String[] opt3 = {
												"Yes",
												"No",
											};
										String ch3 = charResponse(opt3);
										if (ch3.equals("No"))
											repeat = false;
									} else {
										CozyAdventureGUI.addStory("\nYou threw Paper!\n\nJerry threw Scissors!");
										say("\nHeh, looks like I win! Better luck next time buddy!");
										repeat = false;
									}
									break;
								case "C":
									if (JerryChoice.equals("Rock")) {
										CozyAdventureGUI.addStory("\nYou threw Scissors!\n\nJerry threw Rock!");
										say("\nHeh, looks like I win! Better luck next time buddy!");
										repeat = false;
									} else if (JerryChoice.equals("Paper")) {
										CozyAdventureGUI.addStory("\nYou threw Scissors!\n\nJerry threw Paper!");
										say("\nAw, man! You actually got me! I guess you earned this...");
										CozyAdventureGUI.addStory("\nYou obtained the Office Key!");
										Game.inventory.put("officekey", new OfficeKey());
										CozyAdventureGUI.updItems("Office Key", true);
										repeat = false;
										won = true;
									} else {
										CozyAdventureGUI.addStory("\nYou threw Scissors!\n\nJerry threw Scissors!");
										say("\nWoah, a tie! that was close Wanna go again?!");
										String[] opt3 = {
												"Yes",
												"No",
											};
										String ch3 = charResponse(opt3);
										if (ch3.equals("No"))
											repeat = false;
									}
									break;
								default:
									if (JerryChoice.equals("Rock")) {
										CozyAdventureGUI.addStory("\nYou threw Rock!\n\nJerry threw Rock!");
										say("\nWoah, a tie! thanullt was close!");
									} else if (JerryChoice.equals("Paper")) {
										CozyAdventureGUI.addStory("\nYou threw Rock!\n\nJerry threw Paper!");
										say("\nHeh, looks like I win! Better luck next time buddy!");
									} else {
										CozyAdventureGUI.addStory("\nYou threw Rock!\n\nJerry threw Scissors!");
										say("\nAw, man! You actually got me! I guess you earned this...");
										CozyAdventureGUI.addStory("\nYou obtained the Office Key!");
										Game.inventory.put("officekey", new OfficeKey());
										CozyAdventureGUI.updItems("Office Key", true);
										repeat = false;
										won = true;
									}
									break;
								}
							}
						break;
					case "B":
						say("Alright, chickenshit! See ya later!");
						break;
					default:
						say("\nWhat did you say?");
						break;
				}
			}
		}
	}

}
