/*
 * Hero - the base class for the three player classes (Warrior, Mage, Rogue). Adds a level, an energy
 * bar (Rage, Mana or Energy, depending on the class), class special moves and leveling up.
 * No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

public abstract class Hero extends Fighter {
	protected int level = 1;
	protected String energyName;                 // what this class calls its energy
	protected int energy;
	protected int maxEnergy;
	protected int bonusAttack = 0;               // extra attack for this battle only (War Cry)

	public Hero(String name, int maxHp, int attack, int defense, int speed, String energyName, int maxEnergy, int startEnergy) {
		super(name, maxHp, attack, defense, speed);
		this.energyName = energyName;
		this.maxEnergy = maxEnergy;
		this.energy = startEnergy;
	}

	// ---- What makes each class different (every subclass must write these) ----
	public abstract String[] specialNames();     // the class's special moves
	public abstract int[] specialCosts();        // energy each one costs
	public abstract String useSpecial(int which, Enemy enemy);   // does the move, returns what happened

	// Called once at the end of every round (Mage and Rogue regain energy here).
	public void endOfRound() {
	}

	// ---- Shared by every class ----

	// Attack + bonus + a random 0-3.
	public int attackPower() {
		return attack + bonusAttack + random.nextInt(4);
	}

	public String basicAttack(Enemy enemy) {
		int damage = enemy.takeHit(attackPower(), false);
		return name + " attacks " + enemy.getName() + " for " + damage + " damage.";
	}

	public boolean canAfford(int which) {
		return energy >= specialCosts()[which];
	}

	public void spendEnergy(int amount) {
		energy = Math.max(0, energy - amount);
	}

	public int restoreEnergy(int amount) {
		int before = energy;
		energy = Math.min(maxEnergy, energy + amount);
		return energy - before;
	}

	// Level up: every stat goes up and the hero heals a little.
	public void levelUp() {
		level++;
		maxHp += 12;
		attack += 2;
		defense += 1;
		speed += 1;
		maxEnergy += 2;
		heal(12);
	}

	// Full HP and energy (the "heal" reward after a battle).
	public void restoreAll() {
		hp = maxHp;
		energy = maxEnergy;
	}

	// Brings a knocked-out hero back with half HP (Phoenix Feather).
	public void revive() {
		hp = Math.max(1, maxHp / 2);
	}

	// Clears the battle-only effects.
	public void afterBattle() {
		bonusAttack = 0;
		defending = false;
	}

	public String status() {
		return hpBar() + " | " + energyName + " " + energy + "/" + maxEnergy
				+ " | Lv " + level + "  ATK " + attack + "  DEF " + defense + "  SPD " + speed;
	}
}
