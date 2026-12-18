/*
 * Mage - the glass cannon: weak staff and little HP, but strong spells. Regains 3 Mana every round.
 * Specials: Fireball (big damage that ignores defense, grows with level) and Heal Spell.
 * No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

public class Mage extends Hero {
	public Mage() {
		super("Mage", 80, 7, 4, 7, "Mana", 30, 30);
	}

	@Override
	public String[] specialNames() {
		return new String[] {"Fireball", "Heal Spell"};
	}

	@Override
	public int[] specialCosts() {
		return new int[] {10, 8};
	}

	@Override
	public String useSpecial(int which, Enemy enemy) {
		spendEnergy(specialCosts()[which]);
		if (which == 0) {
			int damage = enemy.takeHit(22 + 4 * level + random.nextInt(5), true);   // true = ignores defense
			return name + " casts Fireball! " + enemy.getName() + " burns for " + damage + " damage.";
		}
		int healed = heal(30 + 3 * level);
		return name + " casts Heal Spell and recovers " + healed + " HP.";
	}

	@Override
	public void endOfRound() {
		restoreEnergy(3);                                  // mana comes back each round
	}
}
