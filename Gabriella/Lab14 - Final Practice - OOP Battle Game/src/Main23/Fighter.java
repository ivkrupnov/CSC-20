/*
 * Fighter - the base class for everything that fights (heroes and enemies): name and the basic stats
 * (HP, attack, defense, speed), taking hits, healing and an HP bar. No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

import java.util.Random;

public abstract class Fighter {
	static Random random = new Random();         // shared dice; BattleGame can give it a seed

	protected String name;
	protected int maxHp;
	protected int hp;
	protected int attack;
	protected int defense;
	protected int speed;
	protected boolean defending = false;         // true = this fighter chose Defend this round

	public Fighter(String name, int maxHp, int attack, int defense, int speed) {
		this.name = name;
		this.maxHp = maxHp;
		this.hp = maxHp;                         // start at full health
		this.attack = attack;
		this.defense = defense;
		this.speed = speed;
	}

	public boolean isAlive() {
		return hp > 0;
	}

	// Takes a hit of the given power and returns the damage done (0 = no damage, e.g. dodged).
	// Defense blocks half its value unless ignoreDefense; defending halves what's left; at least 1.
	public int takeHit(int power, boolean ignoreDefense) {
		int damage = ignoreDefense ? power : power - defense / 2;
		if (defending) {
			damage = damage / 2;
		}
		damage = Math.max(1, damage);
		hp = Math.max(0, hp - damage);
		return damage;
	}

	// Heals up to maxHp; returns how much was healed.
	public int heal(int amount) {
		int before = hp;
		hp = Math.min(maxHp, hp + amount);
		return hp - before;
	}

	// e.g. "Slime [######----] 30/50 HP"
	public String hpBar() {
		int filled = (int) Math.round(10.0 * hp / maxHp);
		return name + " [" + "#".repeat(filled) + "-".repeat(10 - filled) + "] " + hp + "/" + maxHp + " HP";
	}

	public String getName() { return name; }
	public int getHp() { return hp; }
	public int getMaxHp() { return maxHp; }
	public int getAttack() { return attack; }
	public int getDefense() { return defense; }
	public int getSpeed() { return speed; }
	public void setDefending(boolean defending) { this.defending = defending; }
}
