/*
 * Warrior - the tank: most HP and defense, slowest. Heavy armor takes 20% off every hit, and every hit
 * taken builds Rage. Specials: Shield Bash (damage + stuns the enemy for a turn) and War Cry
 * (+5 attack for the rest of the battle). No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

public class Warrior extends Hero {
	public Warrior() {
		super("Warrior", 120, 13, 10, 5, "Rage", 10, 0);   // Rage starts empty
	}

	@Override
	public String[] specialNames() {
		return new String[] {"Shield Bash", "War Cry"};
	}

	@Override
	public int[] specialCosts() {
		return new int[] {4, 3};
	}

	@Override
	public String useSpecial(int which, Enemy enemy) {
		spendEnergy(specialCosts()[which]);
		if (which == 0) {
			int damage = enemy.takeHit((int) (attackPower() * 1.2), false);
			enemy.stun();                                       // the enemy loses its next turn
			return name + " bashes " + enemy.getName() + " for " + damage + " damage. " + enemy.getName() + " is stunned!";
		}
		bonusAttack += 5;
		return name + " lets out a War Cry! Attack +5 for this battle.";
	}

	// Basic attacks also build 1 Rage.
	@Override
	public String basicAttack(Enemy enemy) {
		restoreEnergy(1);
		return super.basicAttack(enemy);
	}

	// Armor: 20% less damage; getting hit builds 2 Rage.
	@Override
	public int takeHit(int power, boolean ignoreDefense) {
		int damage = super.takeHit((int) Math.round(power * 0.8), ignoreDefense);
		restoreEnergy(2);
		return damage;
	}
}
