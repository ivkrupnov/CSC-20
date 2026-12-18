/*
 * BattleGame - Lab Assignment 14 additional practice: a text OOP battle game. You have three heroes
 * (Warrior, Mage, Rogue; each keeps its own HP and level) and a shared bag of items. Fight battle after
 * battle (Slime, Goblin, Dragon, then stronger ones), switch heroes between battles, and after each win
 * choose a reward: level up, full heal, or a random item. The game ends when every hero is knocked out
 * or you quit. An optional number after the class name fixes the random seed: java -cp out Main23.BattleGame 7
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class BattleGame {
	public static void main(String[] args) {
		if (args.length > 0) {
			Fighter.random = new Random(Long.parseLong(args[0]));     // same seed = same game
		}
		Scanner input = new Scanner(System.in);

		Hero[] party = {new Warrior(), new Mage(), new Rogue()};
		ArrayList<Item> bag = new ArrayList<>();
		bag.add(new Item.HealthPotion());
		bag.add(new Item.HealthPotion());
		bag.add(new Item.Bomb());

		System.out.println("=== OOP Battle Game ===");
		Hero hero = chooseHero(party, input);
		int round = 1;                                                // which battle is next; enemies get stronger

		while (hero != null) {
			if (!hero.isAlive()) {                                    // the current hero is knocked out
				if (allKnockedOut(party) && !has(bag, Item.PhoenixFeather.class)) {
					System.out.println("\nEvery hero is knocked out. GAME OVER after " + (round - 1) + " wins.");
					break;
				}
				System.out.println(hero.getName() + " is knocked out. Switch heroes or use a Phoenix Feather.");
			}
			Enemy next = nextEnemy(round);
			System.out.println("\n[Camp] Current hero: " + hero.status());
			System.out.println("1. Fight (next: " + next.getName() + ")  2. Switch hero  3. Use an item  4. Party and bag  0. Quit");
			String choice = ask(input, "Choose: ");
			if (choice == null || choice.equals("0")) {
				break;
			} else if (choice.equals("1")) {
				if (!hero.isAlive()) {
					System.out.println("A knocked-out hero can't fight.");
					continue;
				}
				Battle.Result result = new Battle(hero, next, bag, input).fight();
				hero.afterBattle();
				if (result == Battle.Result.QUIT) {
					break;
				} else if (result == Battle.Result.WON) {
					bag.addAll(next.loot());                          // the Goblin gives back what it stole
					if (!next.loot().isEmpty()) {
						System.out.println("You get your stolen items back.");
					}
					round++;
					if (!reward(hero, bag, input)) {
						break;
					}
				}
			} else if (choice.equals("2")) {
				Hero picked = chooseHero(party, input);
				if (picked == null) {
					break;
				}
				hero = picked;
			} else if (choice.equals("3")) {
				Hero target = chooseHero(party, input);              // items can be used on any hero (e.g. revive)
				if (target == null) {
					break;
				}
				Item item = pickItem(bag, target, null, input);
				if (item != null) {
					bag.remove(item);
					System.out.println(item.use(target, null));
				}
			} else if (choice.equals("4")) {
				for (Hero h : party) {
					System.out.println("  " + h.status());
				}
				System.out.println("  Bag: " + (bag.isEmpty() ? "(empty)" : bag));
			}
		}
		System.out.println("Thanks for playing!");
		input.close();
	}

	// Slime, Goblin, Dragon, then the same three again, 15% stronger each round.
	private static Enemy nextEnemy(int round) {
		switch (round % 3) {
			case 1:  return new Slime(round);
			case 2:  return new Goblin(round);
			default: return new Dragon(round);
		}
	}

	// After a win: level up, heal fully, or get a random item. Returns false if the input ran out.
	private static boolean reward(Hero hero, ArrayList<Item> bag, Scanner input) {
		while (true) {
			System.out.println("Victory reward: 1. Level up  2. Full heal  3. Random item");
			String choice = ask(input, "Choose: ");
			if (choice == null) {
				return false;
			} else if (choice.equals("1")) {
				hero.levelUp();
				System.out.println(hero.getName() + " is now level " + hero.level + "! " + hero.status());
				return true;
			} else if (choice.equals("2")) {
				hero.restoreAll();
				System.out.println(hero.getName() + " is fully healed.");
				return true;
			} else if (choice.equals("3")) {
				Item item = Item.random();
				bag.add(item);
				System.out.println("You found: " + item);
				return true;
			}
		}
	}

	// Lists the heroes and returns the one picked (null if the input ran out).
	private static Hero chooseHero(Hero[] party, Scanner input) {
		while (true) {
			for (int i = 0; i < party.length; i++) {
				System.out.println((i + 1) + ". " + party[i].status() + (party[i].isAlive() ? "" : "  (knocked out)"));
			}
			String answer = ask(input, "Pick a hero: ");
			if (answer == null) {
				return null;
			}
			int n = toNumber(answer) - 1;
			if (n >= 0 && n < party.length) {
				return party[n];
			}
		}
	}

	// Lists the items that can be used right now and returns the one picked, or null for "cancel".
	static Item pickItem(ArrayList<Item> bag, Hero hero, Enemy enemy, Scanner input) {
		ArrayList<Item> usable = new ArrayList<>();
		for (Item item : bag) {
			if (item.canUse(hero, enemy)) {
				usable.add(item);
			}
		}
		if (usable.isEmpty()) {
			System.out.println("No item can be used on " + hero.getName() + " right now.");
			return null;
		}
		for (int i = 0; i < usable.size(); i++) {
			System.out.println("  " + (i + 1) + ". " + usable.get(i));
		}
		String answer = ask(input, "Use which item (0 = cancel)? ");
		int n = answer == null ? -1 : toNumber(answer) - 1;
		return (n >= 0 && n < usable.size()) ? usable.get(n) : null;
	}

	private static boolean allKnockedOut(Hero[] party) {
		for (Hero h : party) {
			if (h.isAlive()) {
				return false;
			}
		}
		return true;
	}

	private static boolean has(ArrayList<Item> bag, Class<?> type) {
		for (Item item : bag) {
			if (type.isInstance(item)) {
				return true;
			}
		}
		return false;
	}

	// Prints the prompt and reads one line; null means the input ran out.
	static String ask(Scanner input, String prompt) {
		System.out.print(prompt);
		return input.hasNextLine() ? input.nextLine().trim() : null;
	}

	// "3" -> 3; anything that isn't a number -> -1.
	static int toNumber(String s) {
		try {
			return Integer.parseInt(s.trim());
		} catch (NumberFormatException e) {
			return -1;
		}
	}
}
