/*
 * Enemy - the base class for enemies (Slime, Goblin, Dragon). Stats grow 15% each round, and it can be
 * stunned or poisoned. takeTurn() is a normal attack; each subclass adds its own gimmick.
 * No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

import java.util.ArrayList;

public abstract class Enemy extends Fighter {
	protected boolean stunned = false;           // skips its next turn
	protected int poisonTurns = 0;               // rounds of poison left (5 damage each)

	public Enemy(String name, int maxHp, int attack, int defense, int speed, int round) {
		super(name, scale(maxHp, round), scale(attack, round), scale(defense, round), speed + round - 1);
	}

	// Round 1 = base stats, round 2 = +15%, round 3 = +30%, ...
	private static int scale(int base, int round) {
		return (int) Math.round(base * (1 + 0.15 * (round - 1)));
	}

	// One sentence that tells the player what makes this enemy tricky.
	public abstract String gimmick();

	// The enemy's turn. Default: a normal attack. 'bag' is the player's items (the Goblin steals from it).
	public String takeTurn(Hero hero, ArrayList<Item> bag) {
		return attackHero(hero);
	}

	protected String attackHero(Hero hero) {
		int damage = hero.takeHit(attack + random.nextInt(4), false);
		if (damage == 0) {
			return hero.getName() + " dodges " + name + "'s attack!";
		}
		return name + " hits " + hero.getName() + " for " + damage + " damage.";
	}

	// Items to give back when this enemy is beaten (the Goblin's stolen items).
	public ArrayList<Item> loot() {
		return new ArrayList<>();
	}

	public void stun() {
		stunned = true;
	}

	public void poison(int rounds) {
		poisonTurns = Math.max(poisonTurns, rounds);
	}

	// Called at the start of the enemy's turn: poison damage, and whether a stun makes it skip.
	// Returns a message (or "" if nothing happened).
	public String startOfTurn() {
		String message = "";
		if (poisonTurns > 0) {
			poisonTurns--;
			int damage = takeHit(5, true);
			message = name + " takes " + damage + " poison damage. ";
		}
		return message;
	}

	public boolean useStun() {                   // true (once) if this turn is skipped
		boolean skip = stunned;
		stunned = false;
		return skip;
	}
}
