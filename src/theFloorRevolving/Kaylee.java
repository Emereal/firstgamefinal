package theFloorRevolving;

public class Kaylee extends NPC {
	
	private boolean hungry;
	private boolean first;
	private boolean known;
	
	public Kaylee() {
		super("???");
		hungry = true;
		first = true;
		known = false;
	}
	
	@Override
	public void say(String dia) {
		if (known) {
			CozyAdventureGUI.addStory("\n"+"KAYLEE"+"\n"+dia);
		} else {
			CozyAdventureGUI.addStory("\n"+getName().toUpperCase()+"\n"+dia);
		}
	}
	
	@Override
	public void talk() {
		if (first) {
			say("\nWho... who are you? Do you work here?");
			String[] opt = {
					"Yeah, I work here.",
					"Are you okay?",
//					"Chaos, Chaos!!!"
				};
			int ch = getResponse(opt);
			switch(ch) {
				case 1:
					say("\nThank goodness, I was scared for a moment, you looked just like\n that scary pale clown I saw earlier...");
					String[] opt2 = {
							"A clown?",
							"Do you need any help?",
						};
					int ch2 = getResponse(opt2);
					switch(ch2) {
						case 1:
							say("\nYes, I know it sounds wild, but there was a clown that was making\n people disappear around here!");
							String[] opt3 = {
									"Do you need any help?",
								};
							known = true;
							int ch3 = getResponse(opt3);
							switch(ch3) {
								default:
									say("\nYes, if you could be so kind! My name is Kaylee by the way, I'm an\n intern here if you didn't know already. I've been sitting here for\n a while...\n Could you maybe get me something to eat from the cafeteria?");
									first = false;
									break;
							}
							break;
						case 2:
							known = true;
							say("\nYes, if you could be so kind! My name is Kaylee by the way, I'm an\n intern here if you didn't know already. I've been sitting here for\n a while...\n Could you maybe get me something to eat from the cafeteria?");
							first = false;
							break;
					}
					break;
				case 2:
					say("\nI wish I could say so, but I'm not... I was waiting to give Todd\n his coffee once he got back from the bathroom, but I saw people\n disappearing after a weird clown took them!... I ran up here, but\n ever since an hour ago, I haven't been able to leave the floor.\n I've been hiding here ever since.");
					String[] opt2b = {
							"A clown?",
							"Do you need any help?",
						};
					int ch2b = getResponse(opt2b);
					switch(ch2b) {
						case 1:
							say("\nYes, I know it sounds wild, but there was a clown that was making\n people disappear around here!");
							String[] opt3 = {
									"Do you need any help?",
								};
							known = true;
							int ch3 = getResponse(opt3);
							switch(ch3) {
								default:
									say("\nYes, if you could be so kind! My name is Kaylee by the way, I'm an\n intern here if you didn't know already. I've been sitting here for\n a while...\n Could you maybe get me something to eat from the cafeteria?");
									first = false;
									break;
							}
							break;
						case 2:
							known = true;
							say("\nYes, if you could be so kind! My name is Kaylee by the way, I'm an\n intern here if you didn't know already. I've been sitting here for\n a while...\n Could you maybe get me something to eat from the cafeteria?");
							first = false;
							break;
					}
					break;
			}
		} else {
			if (hungry) {
				if (Game.inventory.containsKey("sandwich")) {
					say("\nDid you end up finding anything?");
					String[] opt = {
							"[Hand the sandwich to Kaylee]",
							"Not yet.",
					};
					int ch = getResponse(opt);
					switch(ch) {
						case 1:
							say("\nThank you so much!!! I don't know how to repay you...\n Wait, it looks like there's some weird piece in this.\n Hold on...");
							CozyAdventureGUI.addStory("\nKaylee found an odd Purple Key and handed it to you!");
							say("\nThis looks important... I hope you can find some use out of it.\n Thank you, and be safe!");
							Game.inventory.put("purplekey", new PurpleKey());
							CozyAdventureGUI.updItems("Purple Key", true);
							hungry = false;
							break;
						case 2:
							say("\nThat's fine!... Just, be quick okay? And don't let that clown find you.");
							break;
						default:
							say("\nWhat did you say?");
							break;
					}
				} else {
					say("\nDid you end up finding anything?");
					String[] opt = {
							"Not yet.",
					};
					int ch = getResponse(opt);
					say("\nThat's fine!... Just, be quick okay? And don't let that clown find you.");
				}
			} else {
				say("\nThanks for checking up on me, but I'll be okay!\n Be safe, and come back alright okay?");
			}
		}
	}

}
