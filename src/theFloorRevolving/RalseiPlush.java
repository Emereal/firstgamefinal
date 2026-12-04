package theFloorRevolving;

public class RalseiPlush extends Item {
	
	private boolean given;
	
	public RalseiPlush() {
		super("Ralsei Plush");
		given = false;
	}
	
	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Floor 1.")) {
			if (given) {
				CozyAdventureGUI.addStoryDtl("You've already given Ralsei away...");
			} else {
				given = true;
				CozyAdventureGUI.addStoryDtl("\nAfter handing the man the small and marketable plushie, his expression\n finally morphs into one of happiness, and he slowly fades away.\n After this, you hear the elevator ding and open, as it seems the man\n was preventing it from working.\n You can now access the next floor!");
				Game.rooms.get("Cubicle").removeItem("jevilscythe");
				MysteriousMan.Vanquish();
			}
		} else {
			CozyAdventureGUI.addStoryDtl("You don't see anyone quite willing to take this plush…");
		}
	}

}
