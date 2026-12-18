/*
 * Rogue - the fastest class (usually goes first). Dodges 25% of all attacks and regains 2 Energy every
 * round. Specials: Backstab (double damage) and Poison Blade (a hit that poisons the enemy for 3 rounds).
 * No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

public class Rogue extends Hero {
	public Rogue() {
		super("Rogue", 95, 11, 6, 12, "Energy", 10, 10);
	}

	@Override
	public String[] specialNames() {
		return new String[] {"Backstab", "Poison Blade"};
	}

	@Override
	public int[] specialCosts() {
		return new int[] {5, 4};
	}

	@Override
	public String useSpecial(int which, Enemy enemy) {
		spendEnergy(specialCosts()[which]);
		if (which == 0) {
			int damage = enemy.takeHit(attackPower() * 2, false);
			return name + " backstabs " + enemy.getName() + " for " + damage + " damage!";
		}
		String hit = basicAttack(enemy);
		enemy.poison(3);
		return hit + " " + enemy.getName() + " is poisoned for 3 rounds.";
	}

	// 25% of attacks miss completely.
	@Override
	public int takeHit(int power, boolean ignoreDefense) {
		if (random.nextInt(100) < 25) {
			return 0;                                      // dodged
		}
		return super.takeHit(power, ignoreDefense);
	}

	@Override
	public void endOfRound() {
		restoreEnergy(2);
	}
}
