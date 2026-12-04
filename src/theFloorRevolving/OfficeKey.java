package theFloorRevolving;

public class OfficeKey extends Item {
	
private boolean usedKey;
	
	public OfficeKey() {
		super("Office Key");
		usedKey = false;
	}
	
	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Floor 1?")) {
			if (usedKey) {
				CozyAdventureGUI.addStoryDtl("You already opened the office door!");
			} else {
				Game.getCurrentRoom().getExit(0).setLockStatus(false);
				usedKey = true;
				CozyAdventureGUI.addStoryDtl("\nUsing the office key, you are able to open the door after trying\n to find the keyhole several times!\n\n Todd's Office is now unlocked!");
			}
		} else
			CozyAdventureGUI.addStoryDtl("You don't see any way to use the office key…");
	}

}
