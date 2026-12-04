package theFloorRevolving;

public class PurpleKey extends Item {
	
private boolean usedKey;
	
	public PurpleKey() {
		super("Purple Key");
		usedKey = false;
	}
	
	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Floor 1...")) {
			if (usedKey) {
				CozyAdventureGUI.addStoryDtl("You've already used the key, and you doubt it'll open anything else.");
			} else {
				Game.getCurrentRoom().getExit(4).setLockStatus(false);
				usedKey = true;
				CozyAdventureGUI.addStoryDtl("\nFunnily enough, you didn't notice that the stairs to the next floor\n were locked behind a warped purple door before. Upon stepping\n close and holding the key out, the key glows bright, and the door\n disappears!\n\nYou can now access the next floor!");
			}
		} else
			CozyAdventureGUI.addStoryDtl("You don't see any way to use this key…");
	}

}
