package theFloorRevolving;

public class SpareKey extends Item {
	
	private boolean used;
	
	public SpareKey() {
		super("Spare Key");
		used = false;
	}
	
	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Floor 1")) {
			if (used) {
				CozyAdventureGUI.addStoryDtl("You've already used your key!");
			} else {
				Game.getCurrentRoom().getExit(4).setLockStatus(false);
				CozyAdventureGUI.addStoryDtl("\nYou used the Spare Key to the next floor!\n\n You can now go to the next floor!");
				used = true;
			}
		} else {
			CozyAdventureGUI.addStoryDtl("You try every opening that seems like a keyhole to no avail!\n Maybe this key works somewhere else?");
		}
	}
}


