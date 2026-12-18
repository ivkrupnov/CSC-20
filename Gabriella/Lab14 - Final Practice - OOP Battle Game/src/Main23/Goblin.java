/*
 * Goblin - fast and sneaky: 30% of its turns it steals a random item from your bag instead of attacking.
 * Beat it to get everything it stole back. No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

import java.util.ArrayList;

public class Goblin extends Enemy {
	private ArrayList<Item> stolen = new ArrayList<>();

	public Goblin(int round) {
		super("Goblin", 60, 10, 4, 10, round);
	}

	@Override
	public String gimmick() {
		return "It steals items from your bag. Defeat it to get them back.";
	}

	@Override
	public String takeTurn(Hero hero, ArrayList<Item> bag) {
		if (!bag.isEmpty() && random.nextInt(100) < 30) {
			Item item = bag.remove(random.nextInt(bag.size()));
			stolen.add(item);
			return name + " snatches your " + item.getName() + "!";
		}
		return attackHero(hero);
	}

	@Override
	public ArrayList<Item> loot() {
		return stolen;
	}
}
