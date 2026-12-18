/*
 * Battle - hosts one fight between the player's hero and an enemy. Each round the faster fighter goes
 * first. The player picks Attack, Defend, a class special, an item or Run; the enemy uses its gimmick.
 * The fight ends when either side reaches 0 HP (or the hero runs away). No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

import java.util.ArrayList;
import java.util.Scanner;

public class Battle {
	public enum Result { WON, LOST, FLED, QUIT }

	private Hero hero;
	private Enemy enemy;
	private ArrayList<Item> bag;
	private Scanner input;
	private boolean quit = false;                // input ran out

	public Battle(Hero hero, Enemy enemy, ArrayList<Item> bag, Scanner input) {
		this.hero = hero;
		this.enemy = enemy;
		this.bag = bag;
		this.input = input;
	}

	public Result fight() {
		System.out.println("\n*** A " + enemy.getName() + " appears! " + enemy.gimmick() + " ***");
		int round = 1;
		while (true) {
			boolean heroFirst = hero.getSpeed() >= enemy.getSpeed();   // the faster one goes first (a tie goes to the hero)
			System.out.println("\n-- Round " + round + " (" + (heroFirst ? hero.getName() : enemy.getName()) + " is faster) --");
			for (int turn = 0; turn < 2; turn++) {
				boolean herosTurn = (turn == 0) == heroFirst;
				if (herosTurn) {
					Result r = heroTurn();
					if (r != null) {
						return r;                                    // ran away or quit
					}
				} else {
					enemyTurn();
				}
				if (!enemy.isAlive()) {
					System.out.println(enemy.getName() + " is defeated!");
					return Result.WON;
				}
				if (!hero.isAlive()) {
					System.out.println(hero.getName() + " is knocked out...");
					return Result.LOST;
				}
			}
			hero.endOfRound();                                       // Mage/Rogue regain energy
			round++;
		}
	}

	// The player's turn. Returns FLED or QUIT to end the battle, or null to keep fighting.
	private Result heroTurn() {
		hero.setDefending(false);                                    // last round's Defend wears off
		System.out.println(hero.status());
		System.out.println(enemy.hpBar());

		// Build the menu: shared options, then this class's specials, then items and Run.
		String[] specials = hero.specialNames();
		int[] costs = hero.specialCosts();
		ArrayList<String> menu = new ArrayList<>();
		menu.add("Attack");
		menu.add("Defend (half damage until your next turn, +2 " + hero.energyName + ")");
		for (int i = 0; i < specials.length; i++) {
			menu.add(specials[i] + " (" + costs[i] + " " + hero.energyName + ")");
		}
		menu.add("Use item (" + bag.size() + " in bag)");
		menu.add("Run");

		while (true) {
			for (int i = 0; i < menu.size(); i++) {
				System.out.print((i + 1) + ". " + menu.get(i) + "   ");
			}
			String answer = BattleGame.ask(input, "\nChoose: ");
			if (answer == null) {
				return Result.QUIT;
			}
			int choice = BattleGame.toNumber(answer) - 1;            // menu index
			int firstSpecial = 2;
			int itemIndex = firstSpecial + specials.length;

			if (choice == 0) {
				System.out.println(hero.basicAttack(enemy));
				return null;
			} else if (choice == 1) {
				hero.setDefending(true);
				hero.restoreEnergy(2);
				System.out.println(hero.getName() + " raises their guard.");
				return null;
			} else if (choice >= firstSpecial && choice < itemIndex) {
				int which = choice - firstSpecial;
				if (!hero.canAfford(which)) {
					System.out.println("Not enough " + hero.energyName + " for " + specials[which] + ".");
					continue;                                        // pick again
				}
				System.out.println(hero.useSpecial(which, enemy));
				return null;
			} else if (choice == itemIndex) {
				Item item = BattleGame.pickItem(bag, hero, enemy, input);
				if (item == null) {
					continue;                                        // cancelled: pick again
				}
				bag.remove(item);
				System.out.println(item.use(hero, enemy));
				return null;
			} else if (choice == itemIndex + 1) {
				int chance = Math.max(10, Math.min(90, 50 + 5 * (hero.getSpeed() - enemy.getSpeed())));
				if (Fighter.random.nextInt(100) < chance) {
					System.out.println(hero.getName() + " got away safely.");
					return Result.FLED;
				}
				System.out.println(hero.getName() + " tried to run but couldn't escape!");
				return null;
			}
			System.out.println("Pick a number from the menu.");
		}
	}

	private void enemyTurn() {
		String poison = enemy.startOfTurn();                         // poison damage first
		if (!poison.isEmpty()) {
			System.out.println(poison.trim());
		}
		if (!enemy.isAlive()) {
			return;                                                  // the poison finished it
		}
		if (enemy.useStun()) {
			System.out.println(enemy.getName() + " is stunned and can't move!");
			return;
		}
		System.out.println(enemy.takeTurn(hero, bag));
	}
}
