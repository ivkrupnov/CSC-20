# Lab Assignment 14 - Final Practice

## Resources

- [Java OOP Example: Student, Teacher, and Course Section](Java%20OOP%20Example_%20Student%2C%20Teacher%2C%20and%20Course%20Section.pdf): `Student`, `Teacher` and `CourseSection` classes plus a `Main` that connects them (composition, has-a)
- [Java Application to Call a Web Service Using GET and POST](1-%20Java%20Application%20to%20Call%20a%20Web%20Service%20Using%20GET%20and%20POST.pdf)
- Their code is already in the Mamoun-Phillips folder: [Student, Teacher and CourseSection](../../Mamoun-Phillips/3%20-%20Class%20Examples/OOP%20and%20Web/Java_OOP_Student_Teacher_CourseSection/) and [the web service client and servers](../../Mamoun-Phillips/2%20-%20Assignments/Web%20Services%20-%20Client%20and%20Servers/)

## Instructions

The Professor has provided these two practices (the PDFs above) to better prepare you for the Final. They may also already be in the Lecture Course or exist as assignments found there.

## Additional practice: OOP battle game

Create a low level game with at least 3 distinct player classes. Each player class should extend from a base class that contains the character's basic information and stats. Each class should augment the base class in some unique way to make it distinct from the other classes.

Create an enemy class that has similar functionality and extended classes. The enemy classes should have some gimmick to make their fights more challenging.

Create another class to host the battle. For each battle, the player/enemy with the highest speed should go first. A fight ends when either the player or the enemy loses all of their health. Users should be able to control their player character and have a variety of options available to them, dependent and not dependent on their class.

Users should be allowed to play multiple rounds/games and be able to switch their character (class) throughout. You may treat each character class as its own distinct unit or the same unit. If you pick the latter, the health should be maintained.

After a battle, you may give the user the option to level up (increase stats), heal, or gain an Item.

Similar to player/enemy classes, the items available should be varied.

## Code

| File | What it does |
| --- | --- |
| [`Main23/Battle.java`](src/Main23/Battle.java) | Hosts one fight between the player's hero and an enemy. Each round the faster fighter goes first. The player picks Attack, Defend, a class special, an item or Run; the enemy uses its gimmick. The fight ends when either side reaches 0 HP (or the hero runs away). No main() here: run BattleGame. |
| [`Main23/BattleGame.java`](src/Main23/BattleGame.java) | Lab Assignment 14 additional practice: a text OOP battle game. You have three heroes (Warrior, Mage, Rogue; each keeps its own HP and level) and a shared bag of items. Fight battle after battle (Slime, Goblin, Dragon, then stronger ones), switch heroes between battles, and after each win choose a reward: level up, full heal, or a random item. The game ends when every hero is knocked out or you quit. An optional number after the class name fixes the random seed: java -cp out Main23.BattleGame 7 |
| [`Main23/Dragon.java`](src/Main23/Dragon.java) | The boss: the most HP and attack. Every third turn it breathes fire, which ignores defense. It takes a deep breath the turn before, so you can Defend (half damage) in time. No main() here: run BattleGame. |
| [`Main23/Enemy.java`](src/Main23/Enemy.java) | The base class for enemies (Slime, Goblin, Dragon). Stats grow 15% each round, and it can be stunned or poisoned. takeTurn() is a normal attack; each subclass adds its own gimmick. No main() here: run BattleGame. |
| [`Main23/Fighter.java`](src/Main23/Fighter.java) | The base class for everything that fights (heroes and enemies): name and the basic stats (HP, attack, defense, speed), taking hits, healing and an HP bar. No main() here: run BattleGame. |
| [`Main23/Goblin.java`](src/Main23/Goblin.java) | Fast and sneaky: 30% of its turns it steals a random item from your bag instead of attacking. Beat it to get everything it stole back. No main() here: run BattleGame. |
| [`Main23/Hero.java`](src/Main23/Hero.java) | The base class for the three player classes (Warrior, Mage, Rogue). Adds a level, an energy bar (Rage, Mana or Energy, depending on the class), class special moves and leveling up. No main() here: run BattleGame. |
| [`Main23/Item.java`](src/Main23/Item.java) | The base class for items in the bag, plus six kinds of item: Health Potion, Energy Tonic, Bomb (battle only), Whetstone (+3 attack for good), Swift Boots (+3 speed for good) and Phoenix Feather (revives a knocked-out hero). No main() here: run BattleGame. |
| [`Main23/Mage.java`](src/Main23/Mage.java) | The glass cannon: weak staff and little HP, but strong spells. Regains 3 Mana every round. Specials: Fireball (big damage that ignores defense, grows with level) and Heal Spell. No main() here: run BattleGame. |
| [`Main23/Rogue.java`](src/Main23/Rogue.java) | The fastest class (usually goes first). Dodges 25% of all attacks and regains 2 Energy every round. Specials: Backstab (double damage) and Poison Blade (a hit that poisons the enemy for 3 rounds). No main() here: run BattleGame. |
| [`Main23/Slime.java`](src/Main23/Slime.java) | Weak and slow, but it regenerates 5 HP at the start of each of its turns, so it must be beaten quickly. No main() here: run BattleGame. |
| [`Main23/Warrior.java`](src/Main23/Warrior.java) | The tank: most HP and defense, slowest. Heavy armor takes 20% off every hit, and every hit taken builds Rage. Specials: Shield Bash (damage + stuns the enemy for a turn) and War Cry (+5 attack for the rest of the battle). No main() here: run BattleGame. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab14 - Final Practice - OOP Battle Game"
javac -d out $(find src -name "*.java")
java -cp out Main23.BattleGame
```
<!-- vscode-run:end -->
