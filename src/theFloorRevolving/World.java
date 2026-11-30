package theFloorRevolving;

//import java.util.Scanner;

public class World {
	public static Room buildWorld() {
		Room cubicle = new Room("Cubicle", Game.loadDescription("Cubicle"));
		Room floor1a = new Room("Floor 1", Game.loadDescription("Floor 1"));
		Room cafeteria = new Room("Cafeteria", Game.loadDescription("Cafeteria"));
		Room office = new Room("Office", Game.loadDescription("Office"));
		Room floor1b = new Room("Floor 1?", "\nDespite what you read on the sign and what the room description tells you, \nyou have a sneaking suspicion that the floor above the first floor shouldn't be named 'Floor 1'. \nDespite that, there's no bathroom in sight, and it seems like everything warped a little. \nThere's even a Cafeteria here... as far as you remember (which isn't very long ago), there wasn't a Cafeteria on the first floor. Maybe you could grab something to eat? ");
		Room floor1c = new Room("Floor 1...", "So, this is definitely not the first floor. \nThere's no people around, and the only thing left are empty cubicles with weird non-euclidean desks. \nYou definitely won't stay for long... but, there is a cafeteria in the distance.");
		Room floor1d = new Room("Floor 1.", "Again? You thought you'd be done by now... however, there was a change in scenery! \nYou can't tell if that's a good or bad thing, but you definitely needed that. \nAround you is a grassy garden, with a nice stream running through the middle. \nHowever, of course, you're enclosed in concrete walls and a ceiling. \nYour only way forward seems to be a single elevator, but its inoperational. \nMaybe you can look around and find something?");
		Room floor2 = new Room("Floor 2", "Uhh... second floor poggies?");
		Room bathroom = new Room("Bathroom", "\nThis is it, what you've done all this work to do. \nWhat most would see as a semi-sanitary, basic bathroom with one broken soap dispenser, looks more like heaven right now than a dingy restroom. \nBut... the stalls are locked. It doesn't seem like there's any water to flush the Men's Room urinals either... \nRather than leaving a gift in there, you decide to figure something out in lieu of losing your job over sanitation concerns. ");
		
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
		
		cubicle.addItem("jevilscythe", new Item("Jevil Scythe")); //edit to only appear post to talking to the 1d NPC
		cubicle.addItem("itemvoweltest", new Item("Item Vowel Test"));
		office.addItem("ralseiplush", new Item("Ralsei Plush")); //edit to only appear post to talking to the 1d NPC
		cubicle.addHeavyItem("desk", new Item("Desk"));
		cafeteria.addHeavyItem("roundtable", new Item("Round Table"));
		office.addHeavyItem("desk2", new Item("Desk"));
		floor1a.addItem("floor2keycarda", new Item("Floor 2 Keycard A"));
		cafeteria.addItem("gourmetlunch", new Item("Gourmet Lunch"));
		cafeteria.addItem("moss", new Item("Moss"));
		
		office.setLockStatus(true);
		floor1b.setLockStatus(true);
		floor1c.setLockStatus(true);
		floor1d.setLockStatus(true);
		floor2.setLockStatus(true);
		bathroom.setLockStatus(true);
		
		return cubicle;		
	}
	public static void main(String[] args) {
		System.out.println("Wait you aren't supposed to be here go to theFloorRevolving/src/theFloorRevolving/Game.java bro");
	}
	
}
