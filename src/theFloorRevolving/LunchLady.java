package theFloorRevolving;

public class LunchLady extends NPC {
	
	private boolean clean;
	private boolean first;
	private boolean done;
	
	public LunchLady() {
		super("Lunch Lady");
		first = true;
		clean = false;
		done = false;
	}
	
	@Override
	public void talk() {
		if (first) {
			say("\nWhadd'ya need?");
			String[] opt = {
					"Do you have any food?",
					"You sound upset.",
				};
			int ch = getResponse(opt);
			switch(ch) {
				case 1:
					say("\nIt just so happens that the last guy took the rest of the sloppy joe,\n we're out right now. I needa clean up anyways, so unless ya do my\n job for me while I look for somethin' else, yer outta luck.");
					String[] opt2 = {
							"Can I get some food if I do it for you?",
						};
					int ch2 = getResponse(opt2);
					switch(ch2) {
						default:
							say("Well aint' that somethin! Alright then, go ahead, but don't come back\n 'till you've cleaned every table on these floors.");
							first = false;
							break;
					}
					break;
				case 2:
					say("\nAint' you smart as a beagle? I am upset since you decided to include yer'self,\n I have to go around this darn buildin' and clean up all the tables.");
					String[] opt2b = {
							"Can I get some food if I do it for you?",
						};
					int ch2b = getResponse(opt2b);
					switch(ch2b) {
						default:
							say("Well aint' that somethin! Alright then, go ahead, but don't come back\n 'till you've cleaned every table on these floors.");
							first = false;
							break;
					}
					break;
				default:
					say("Speak up, or no service.");
					break;
			}
		} else {
			if (Game.cleaned.size()>=4)
				clean = true;
			if (done) {
				say("\nEnjoy yer' sandwich!");
			} else {
				if (clean) {
					say("\nDid you get all those tables cleaned for me?");
					String[] opt = {
							"Yes ma'am.",
							"No?",
						};
					int ch = getResponse(opt);
					switch(ch) {
						case 1:
							say("\nWell I'll be damned! You really are a handy helper to have around!\n I suppose I should reward you for your hard work, you must be starvin'.");
							Game.inventory.put("sandwich", new Item("Sandwich"));
							CozyAdventureGUI.addStory("You got a Sandwich!!!!");
							CozyAdventureGUI.updItems("Sandwich", true);
							done = true;
							break;
						case 2:
							String[] optb = {
									"No?",
								};
							int chb = getResponse(optb);
							say("\nWell then get out of here, lad! Get to scrubbin!");
							break;
					}
				} else {
					say("\nDid you get all those tables cleaned for me?");
					String[] opt = {
							"No?",
						};
					int ch = getResponse(opt);
					say("\nWell then get out of here, lad! Get to scrubbin!");
				}
			}
		}
	}

}
