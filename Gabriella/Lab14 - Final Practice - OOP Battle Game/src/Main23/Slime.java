/*
 * Slime - weak and slow, but it regenerates 5 HP at the start of each of its turns, so it must be beaten
 * quickly. No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

import java.util.ArrayList;

public class Slime extends Enemy {
	public Slime(int round) {
		super("Slime", 50, 8, 2, 3, round);
	}

	@Override
	public String gimmick() {
		return "It regenerates 5 HP every turn. Hit it hard!";
	}

	@Override
	public String takeTurn(Hero hero, ArrayList<Item> bag) {
		int healed = heal(5);
		String regen = healed > 0 ? name + " regenerates " + healed + " HP. " : "";
		return regen + attackHero(hero);
	}
}
