package theFloorRevolving;

public class JevilScythe extends Item {
	
private boolean used;
	
	public JevilScythe() {
		super("Jevil Scythe");
		used = false;
	}
	
	@Override
	public void use() {
		if (Game.getCurrentRoom().getName().equals("Floor 1.")) {
			if (used) {
				CozyAdventureGUI.addStoryDtl("You've already slain them.");
			} else {
				used = true;
				CozyAdventureGUI.addStoryDtl("\nBefore the man can fully process his untimely demise, you raise\n the scythe, and arc directly through him.\n\nThe man who speaks in hands fades away into dust staining your scythe,\n as the elevator regains its power and opens its doors with a ding.\n\nYou're finally free.");
				if (Game.rooms.get("Office").getItem("ralseiplush")!=null)
					Game.rooms.get("Office").removeItem("ralseiplush");
				MysteriousMan.Vanquish();
			}
		} else if (Game.getCurrentRoom().isNPC()){
			CozyAdventureGUI.addStoryDtl("You raise your arm, and slash through them.\n Your LVL has increased!");
			Game.getCurrentRoom().removeNPC();
			if (Game.rooms.get("Office").getItem("ralseiplush")!=null)
				Game.rooms.get("Office").removeItem("ralseiplush");
		} else {
			CozyAdventureGUI.addStoryDtl("Not yet...");
		}
	}

}
