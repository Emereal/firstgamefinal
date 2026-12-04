package theFloorRevolving;

//import java.util.Scanner;

public class World {
	private static String user;
	public static Room buildWorld() {
		Room cubicle = new Room("Cubicle", Game.loadDescription("Cubicle"));
		Room floor1a = new Room("Floor 1", Game.loadDescription("Floor 1"));
		Room cafeteria = new Room("Cafeteria", Game.loadDescription("Cafeteria"));
		Room office = new Room("Office", Game.loadDescription("Office"));
		Room floor1b = new Room("Floor 1?", Game.loadDescription("Floor 1?"));
		Room floor1c = new Room("Floor 1...", Game.loadDescription("Floor 1..."));
		Room floor1d = new Room("Floor 1.", Game.loadDescription("Floor 1."));
		Room floor2 = new Room("Floor 2", Game.loadDescription("Floor 2"));
		Room bathroom = new Room("Bathroom", Game.loadDescription("Bathroom"));
		
		
		cubicle.addExit(floor1a, 0); // 0=east, 1=west, 2=north, 3=south, 4=up, 5=down... east to the main floor, 1a
		floor1a.addExit(cubicle, 1); // west to your cubicle
		floor1a.addExit(floor1b, 4); // up to the next floor, 1b
		floor1b.addExit(floor1a, 5); // down to the last floor, 1a
		floor1b.addExit(office, 0); // east to the office
		floor1b.addExit(floor1c, 4); // up to the next floor, 1c
		office.addExit(floor1b, 1); // west to the main floor, 1b
		floor1c.addExit(floor1b, 5); // down to the last floor, 1b
		floor1c.addExit(cafeteria, 0); // east to the cafeteria
		floor1c.addExit(floor1d, 4); // up to the last 1st floor, 1d
		cafeteria.addExit(floor1c, 1); // west to the main floor, 1c
		floor1d.addExit(floor1c, 5); // down to the last floor, 1c
		floor1d.addExit(floor2, 4); // up to the second floor
		floor2.addExit(floor1d, 5); // down to the last floor, 1d
		floor2.addExit(bathroom, 2); // north to the bathroom!
		bathroom.addExit(floor2, 3); // south to the second floor
		
//		cubicle.addItem("jevilscythe", new Item("Jevil Scythe")); //edit to only appear post to talking to the 1d NPC
		cubicle.addItem("itemvoweltest", new Item("Item Vowel Test"));
//		office.addItem("ralseiplush", new Item("Ralsei Plush")); //edit to only appear post to talking to the 1d NPC
		cubicle.addHeavyItem("desk", new Item("Desk"));
		cafeteria.addHeavyItem("roundtable", new Item("Round Table"));
		office.addHeavyItem("vintagedesk", new Item("Vintage Desk"));
		cafeteria.addItem("gourmetlunch", new Item("Gourmet Lunch"));
		cafeteria.addItem("moss", new Item("Moss"));
		floor1b.addHeavyItem("breakroomtable", new Item("Break Room Table"));
		office.addItem("keycard", new FloorCKeycard());
		
		floor1a.addNPC("janice", new Janice());
		floor1b.addNPC("jerry", new Jerry());
		floor1c.addNPC("girl", new Kaylee());
		cafeteria.addNPC("lunchlady", new LunchLady());
		floor1d.addNPC("man", new MysteriousMan());
		
		office.setLockStatus(true);
		floor1b.setLockStatus(true);
		floor1c.setLockStatus(true);
		floor1d.setLockStatus(true);
		floor2.setLockStatus(true);
		
		return cubicle;		
	}
	public static void main(String[] args) {
		System.out.println("Wait you aren't supposed to be here go to theFloorRevolving/src/theFloorRevolving/Game.java bro");
	}
	
}
