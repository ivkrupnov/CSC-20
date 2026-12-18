/*
 * Item - the base class for items in the bag, plus six kinds of item: Health Potion, Energy Tonic, Bomb
 * (battle only), Whetstone (+3 attack for good), Swift Boots (+3 speed for good) and Phoenix Feather
 * (revives a knocked-out hero). No main() here: run BattleGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main23.BattleGame
 */
package Main23;

public abstract class Item {
	protected String name;
	protected String description;

	public Item(String name, String description) {
		this.name = name;
		this.description = description;
	}

	// Can this item be used on this hero right now? 'enemy' is null outside a battle.
	public abstract boolean canUse(Hero hero, Enemy enemy);

	// Uses the item and returns what happened.
	public abstract String use(Hero hero, Enemy enemy);

	public String getName() {
		return name;
	}

	public String toString() {
		return name + " (" + description + ")";
	}

	// A random item, for the "gain an item" reward.
	public static Item random() {
		switch (Fighter.random.nextInt(6)) {
			case 0:  return new HealthPotion();
			case 1:  return new EnergyTonic();
			case 2:  return new Bomb();
			case 3:  return new Whetstone();
			case 4:  return new SwiftBoots();
			default: return new PhoenixFeather();
		}
	}

	// ---------- The six kinds of item (nested classes: Item.HealthPotion, Item.Bomb, ...) ----------

	public static class HealthPotion extends Item {
		HealthPotion() { super("Health Potion", "heals 35 HP"); }
		public boolean canUse(Hero hero, Enemy enemy) { return hero.isAlive() && hero.getHp() < hero.getMaxHp(); }
		public String use(Hero hero, Enemy enemy) { return hero.getName() + " drinks a Health Potion and heals " + hero.heal(35) + " HP."; }
	}

	public static class EnergyTonic extends Item {
		EnergyTonic() { super("Energy Tonic", "fills your Rage/Mana/Energy"); }
		public boolean canUse(Hero hero, Enemy enemy) { return hero.isAlive(); }
		public String use(Hero hero, Enemy enemy) { return hero.getName() + " gains " + hero.restoreEnergy(99) + " " + hero.energyName + "."; }
	}

	public static class Bomb extends Item {
		Bomb() { super("Bomb", "25 damage to the enemy, ignores defense; battle only"); }
		public boolean canUse(Hero hero, Enemy enemy) { return enemy != null; }
		public String use(Hero hero, Enemy enemy) { return "BOOM! The bomb hits " + enemy.getName() + " for " + enemy.takeHit(25, true) + " damage."; }
	}

	public static class Whetstone extends Item {
		Whetstone() { super("Whetstone", "+3 attack for good"); }
		public boolean canUse(Hero hero, Enemy enemy) { return hero.isAlive(); }
		public String use(Hero hero, Enemy enemy) { hero.attack += 3; return hero.getName() + " sharpens their weapon. Attack is now " + hero.attack + "."; }
	}

	public static class SwiftBoots extends Item {
		SwiftBoots() { super("Swift Boots", "+3 speed for good"); }
		public boolean canUse(Hero hero, Enemy enemy) { return hero.isAlive(); }
		public String use(Hero hero, Enemy enemy) { hero.speed += 3; return hero.getName() + " puts on Swift Boots. Speed is now " + hero.speed + "."; }
	}

	public static class PhoenixFeather extends Item {
		PhoenixFeather() { super("Phoenix Feather", "revives a knocked-out hero with half HP"); }
		public boolean canUse(Hero hero, Enemy enemy) { return !hero.isAlive(); }
		public String use(Hero hero, Enemy enemy) { hero.revive(); return hero.getName() + " is revived with " + hero.getHp() + " HP!"; }
	}
}
