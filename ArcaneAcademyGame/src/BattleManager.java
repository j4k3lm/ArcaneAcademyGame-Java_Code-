import java.util.*;

public class BattleManager {

    public void fight(Player player, Enemy enemy, List<Question> questions) {
        Scanner sc = new Scanner(System.in);

        int questionIndex = 0;

        while (enemy.isAlive() && player.getHP() > 0 && questionIndex < questions.size()) {
            Question q = questions.get(questionIndex);

            System.out.println("\n=== BATTLE ===");
            System.out.println("Enemy: " + enemy.getName());
            System.out.println("Enemy HP: " + enemy.getHp());
            System.out.println("Your HP: " + player.getHP());

            System.out.println("\n1. Answer Question");
            System.out.println("2. Cast Spell");
            System.out.print("Choose: ");

            String action = sc.nextLine();

            if (action.equals("1")) {
                q.display();

                System.out.print("Answer A/B/C: ");
                String ans = sc.nextLine();

                if (q.checkAnswer(ans)) {
                    System.out.println("Correct! You attacked the enemy.");
                    enemy.takeDamage(20);
                    player.addCorrect();
                } else {
                    System.out.println("Wrong! The enemy attacked you.");
                    player.takeDamage(15);
                    player.addWrong();
                }

                questionIndex++;

            } else if (action.equals("2")) {
                List<Spell> spells = player.getSpells();

                System.out.println("\n=== SPELLS ===");

                for (int i = 0; i < spells.size(); i++) {
                    Spell s = spells.get(i);
                    System.out.println((i + 1) + ". " + s.getName() +
                            " Mana: " + s.getManaCost() +
                            " Damage: " + s.getDamage());
                }

                System.out.print("Choose spell number: ");
                int choice = Integer.parseInt(sc.nextLine()) - 1;

                if (choice >= 0 && choice < spells.size()) {
                    Spell s = spells.get(choice);

                    if (player.getMana() >= s.getManaCost()) {
                        player.useMana(s.getManaCost());
                        enemy.takeDamage(s.getDamage());
                        System.out.println("You casted " + s.getName() + "!");
                    } else {
                        System.out.println("Not enough mana!");
                    }
                }
            } else {
                System.out.println("Invalid choice.");
            }
        }

        if (player.getHP() <= 0) {
            System.out.println("\nYou have run out of HP!");
            System.out.println("GAME OVER");
            System.exit(0);
        }

        if (!enemy.isAlive()) {
            System.out.println("\nEnemy defeated!");
        } else {
            System.out.println("\nBattle finished.");
        }
    }
}