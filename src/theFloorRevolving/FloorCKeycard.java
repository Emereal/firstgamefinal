package theFloorRevolving;

public class FloorCKeycard extends Item {
	
	private boolean used;
	
	public FloorCKeycard() {
		super("Keycard");
		used = false;
	}
	
	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Floor 1?")) {
			Game.getCurrentRoom().getExit(4).setLockStatus(false);
			CozyAdventureGUI.addStory("\nYou used the Keycard to unlock the stairwell!\n\n You traveled to the next floor!");
			Game.move("up");
			used = true;
		} else {
			CozyAdventureGUI.addStoryDtl("\nThere doesn't seem to be any scanners around that work on this keycard.\n Maybe this key works somewhere else?");
		}
	}

}
