/*
 * Dragon - the boss: the most HP and attack. Every third turn it breathes fire, which ignores defense.
 * It takes a deep breath the turn before, so you can Defend (half damage) in time.
 * No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

import java.util.ArrayList;

public class Dragon extends Enemy {
	private int turns = 0;

	public Dragon(int round) {
		super("Dragon", 140, 15, 8, 6, round);
	}

	@Override
	public String gimmick() {
		return "Every third turn it breathes fire, which ignores defense. Defend when it inhales!";
	}

	@Override
	public String takeTurn(Hero hero, ArrayList<Item> bag) {
		turns++;
		if (turns % 3 == 2) {
			return name + " takes a deep breath... (Defend now!)";     // the warning turn
		}
		if (turns % 3 == 0) {
			int damage = hero.takeHit(attack * 2, true);             // true = ignores defense
			return damage == 0 ? hero.getName() + " dodges the fire breath!"
					: name + " breathes fire on " + hero.getName() + " for " + damage + " damage!";
		}
		return attackHero(hero);
	}
}
