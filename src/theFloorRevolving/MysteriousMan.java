package theFloorRevolving;

public class MysteriousMan extends NPC {
	
	private static boolean vanquished;
	private boolean first;
	private boolean artifact;
	
	public MysteriousMan() {
		super("Man In Green");
		vanquished = false;
		first = true;
		artifact = false;
	}
	
	public static void Vanquish() {
		vanquished = true;
		Game.getCurrentRoom().getExit(4).setLockStatus(false);
	}
	
	@Override
	public void talk() {
		if (first) {
			CozyAdventureGUI.addStory("\nUpon approaching the man in green, it is obvious that he is different\n from the others, if it wasn't obvious by the holes in his hands.");
			say("\nLIFW XYK AJMMWGCLL... FIONY MLVS TG FI..."); //vigenere cypher, key = gaster
			String[] opt = {
					"Could you repeat that for me?",
					"???",
					"Bring the artifacts to me.",
				};
			int ch = getResponse(opt);
			switch(ch) {
				case 3:
					say("\nMOGW...");
					CozyAdventureGUI.addStory("\nThe floor rumbled in the presence of something powerful,\n as you feel a shift both in yourself and the environment!\n Items may have appeared where they were not before!");
					Game.rooms.get("Cubicle").addItem("jevilscythe", new JevilScythe());
					Game.rooms.get("Office").addItem("ralseiplush", new RalseiPlush());
					first = false;
					break;
				default:
					break;
			}
		} else {
			if (!vanquished) {
				if (Game.inventory.containsKey("jevilscythe")||Game.inventory.containsKey("ralseiplush"))
					artifact = true;
				if (artifact) {
					CozyAdventureGUI.addStoryDtl("\nThe man seems to acknowledge you slightly, as if sensing your artifact. Will you use it?");
				}
				CozyAdventureGUI.addStoryDtl("\nThe man seems to be awaiting something.");
			}
		}
	}

}
