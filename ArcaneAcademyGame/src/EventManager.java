import java.util.*;

public class EventManager {
    private Player player;
    private Scanner sc = new Scanner(System.in);

    public EventManager(Player player) {
        this.player = player;
    }

    // ================= LEVEL 1 =================
    public void startLevel1() {
        AsciiArt.showLevel1();

        StoryAnimator.animate("CLASSROOM OF TRIALS");

        QuestionDAO questionDAO = new QuestionDAO();
        BattleManager battleManager = new BattleManager();
        InventoryDAO inventoryDAO = new InventoryDAO();
        PlayerDAO playerDAO = new PlayerDAO();

        System.out.println("\nYou wake up in a strange classroom...");
        System.out.println("Teacher: The Academy has fallen...");
        System.out.println("Teacher: Only knowledge can restore it.");
        System.out.println("Teacher: Answer correctly... or be consumed.");

        System.out.println("\nA Paper Spirit appears!");
        AsciiArt.showEnemy1();

        List<Question> tutorialQuestions = questionDAO.getQuestionsByEventId(2);
        battleManager.fight(player, new Enemy("Paper Spirit", 40), tutorialQuestions);

        System.out.println("\nYou search a desk...");
        System.out.println("You found: Notebook!");

        player.getInventory().addItem("Notebook");
        inventoryDAO.addItemToPlayer(player.getId(), 1);

        System.out.println("\nTwo Paper Spirits appear!");

        List<Question> miniQuestions = questionDAO.getQuestionsByEventId(4);
        battleManager.fight(player, new Enemy("Stronger Paper Spirit", 50), miniQuestions);

        System.out.println("\nThe blackboard glows...");
        askQuestionsFromDatabase(5, 10);

        System.out.println("\nMini Boss: Chalk Golem appears!");

        List<Question> bossQuestions = questionDAO.getQuestionsByEventId(6);
        battleManager.fight(player, new Enemy("Chalk Golem", 100), bossQuestions);

        player.addXp(50);
        player.addGold(30);

        System.out.println("\nTeacher: You've restored this room...");
        System.out.println("Teacher: But the Academy is still broken...");
        System.out.println("Teacher: Go to the Library next.");

        playerDAO.updatePlayerStats(player);

        player.displayStats();

        System.out.println("\nDo you want to continue to Level 2: Library of Whispering Pages?");
        System.out.print("Type Y for yes or N for no: ");
        String next = sc.nextLine();

        if (next.equalsIgnoreCase("Y")) {
            startLevel2();
        } else {
            System.out.println("Progress saved. You may continue next time.");
        }
    }

    // ================= LEVEL 2 =================
    public void startLevel2() {
        AsciiArt.showLevel2();

        StoryAnimator.animate("LIBRARY OF WHISPERING PAGES");

        QuestionDAO questionDAO = new QuestionDAO();
        BattleManager battleManager = new BattleManager();
        InventoryDAO inventoryDAO = new InventoryDAO();
        PlayerDAO playerDAO = new PlayerDAO();

        System.out.println("\nYou enter the Library of Whispering Pages...");
        System.out.println("The air hums with unseen magic.");
        System.out.println("Teacher: Be careful. Some knowledge is trapped, and some is corrupted.");
        System.out.println("Teacher: Choose wisely.");

        System.out.println("\nFloating books suddenly fly toward you!");
        List<Question> floatingBookQuestions = questionDAO.getQuestionsByEventId(9);
        battleManager.fight(player, new Enemy("Floating Books", 60), floatingBookQuestions);

        System.out.println("\nYou find a hidden scroll behind a bookshelf.");
        System.out.println("The scroll gives you bonus knowledge.");
        player.addXp(20);

        System.out.println("\nA locked door blocks your path.");
        System.out.println("The door whispers: Answer my riddle to enter.");
        askQuestionsFromDatabase(11, 10);

        System.out.println("\nMini Boss: Shadow Librarian appears!");
        System.out.println("The Shadow Librarian can deflect weak spells.");

        List<Question> bossQuestions = questionDAO.getQuestionsByEventId(12);
        battleManager.fight(player, new Enemy("Shadow Librarian", 80), bossQuestions);

        System.out.println("\nDo you want to explore the side shelves for bonus rewards?");
        System.out.print("Type Y for yes or N for no: ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("Y")) {
            System.out.println("\nYou explore the side shelves...");
            askQuestionsFromDatabase(13, 10);

            System.out.println("\nYou found a Cheat Sheet!");
            player.getInventory().addItem("Cheat Sheet");
            inventoryDAO.addItemToPlayer(player.getId(), 3);

            player.addXp(30);
            player.addGold(20);
        } else {
            System.out.println("\nYou skipped the side shelves.");
        }

        System.out.println("\nTeacher: You've purified the Library of Whispering Pages...");
        System.out.println("Teacher: Next stop: Alchemy Lab. Beware of volatile experiments.");

        player.addXp(80);
        player.addGold(50);

        playerDAO.updatePlayerStats(player);

        System.out.println("\n===== LEVEL 2 COMPLETE =====");
        player.displayStats();

        System.out.println("\nDo you want to continue to Level 3: Alchemy Laboratory?");
        System.out.print("Type Y for yes or N for no: ");
        String next = sc.nextLine();

        if (next.equalsIgnoreCase("Y")) {
            startLevel3();
        } else {
            System.out.println("Progress saved. You may continue next time.");
        }
    }

    // ================= LEVEL 3 =================
    public void startLevel3() {
        AsciiArt.showLevel3();

        StoryAnimator.animate("ALCHEMY LABORATORY");

        QuestionDAO questionDAO = new QuestionDAO();
        BattleManager battleManager = new BattleManager();
        InventoryDAO inventoryDAO = new InventoryDAO();
        PlayerDAO playerDAO = new PlayerDAO();

        System.out.println("\nYou step into the Alchemy Laboratory...");
        System.out.println("The air is thick with magic and strange chemicals.");
        System.out.println("Bubbling potions shake on the tables.");
        System.out.println("Teacher: Beware! Even the knowledge here is volatile.");
        System.out.println("Teacher: Solve the puzzles, or pay the price.");

        System.out.println("\nThree bubbling potions appear before you.");
        System.out.println("Each potion contains a question.");
        System.out.println("Choose wisely to avoid magical damage.");
        askQuestionsFromDatabase(16, 10);

        System.out.println("\nThe potion table glows.");
        System.out.println("You unlocked the spell: Alchemist's Flame!");
        player.addXp(20);

        System.out.println("\nMutant creatures crawl across the laboratory tables!");
        System.out.println("Enemies: Potion Golems and Mutated Frogs");

        List<Question> mutantQuestions = questionDAO.getQuestionsByEventId(17);
        battleManager.fight(player, new Enemy("Potion Golem and Mutated Frog", 90), mutantQuestions);

        System.out.println("\nYou enter the Experiment Riddle Room.");
        System.out.println("Chemical symbols float in the air.");
        System.out.println("You must solve the riddles to unlock the next path.");
        askQuestionsFromDatabase(18, 10);

        System.out.println("\nMini Boss: Alchemical Guardian appears!");
        System.out.println("A giant Philosopher's Stone Golem blocks your path.");
        System.out.println("Its shield can only be broken by correct answers.");

        List<Question> bossQuestions = questionDAO.getQuestionsByEventId(19);
        battleManager.fight(player, new Enemy("Alchemical Guardian", 120), bossQuestions);

        System.out.println("\nThe guardian collapses into glowing dust.");
        System.out.println("You unlocked the spell: Elixir Blast!");

        System.out.println("\nYou discover an alchemy crafting table.");
        System.out.println("You can craft simple items using your collected coins.");
        System.out.println("Available item: Energy Drink");
        System.out.println("Cost: 20 gold");
        System.out.print("Do you want to craft Energy Drink? Type Y for yes or N for no: ");

        String craftChoice = sc.nextLine();

        if (craftChoice.equalsIgnoreCase("Y")) {
            if (player.getGold() >= 20) {
                player.addGold(-20);
                player.getInventory().addItem("Energy Drink");
                inventoryDAO.addItemToPlayer(player.getId(), 2);

                System.out.println("You crafted Energy Drink!");
            } else {
                System.out.println("Not enough gold to craft Energy Drink.");
            }
        } else {
            System.out.println("You skipped crafting.");
        }

        System.out.println("\nTeacher: You've mastered the Alchemy Laboratory!");
        System.out.println("Teacher: Your spells are stronger, and your mind is sharper.");
        System.out.println("Teacher: Next is the Cursed Gymnasium. Speed and reflexes will be tested.");

        player.addXp(100);
        player.addGold(70);

        playerDAO.updatePlayerStats(player);

        System.out.println("\n===== LEVEL 3 COMPLETE =====");
        player.displayStats();

        System.out.println("\nDo you want to continue to Level 4: Cursed Gymnasium?");
        System.out.print("Type Y for yes or N for no: ");
        String next = sc.nextLine();

        if (next.equalsIgnoreCase("Y")) {
            startLevel4();
        } else {
            System.out.println("Progress saved. You may continue next time.");
        }
    }

    // ================= LEVEL 4 =================
    public void startLevel4() {
        showLevel4Art();

        StoryAnimator.animate("CURSED GYMNASIUM");

        QuestionDAO questionDAO = new QuestionDAO();
        BattleManager battleManager = new BattleManager();
        PlayerDAO playerDAO = new PlayerDAO();

        System.out.println("\nYou enter the Cursed Gymnasium...");
        System.out.println("The floor shakes. Platforms move faster than before.");
        System.out.println("Shadow Sprites rush around the arena.");
        System.out.println("Teacher: This level will test not just your knowledge, but your reflexes!");
        System.out.println("Teacher: One mistake can be costly!");

        System.out.println("\nShadow Sprite Frenzy begins!");
        System.out.println("Timed challenge style: answer quickly and carefully.");
        System.out.println("Wrong answers in this level deal heavier damage.");

        List<Question> spriteQuestions = questionDAO.getQuestionsByEventId(23);
        battleManager.fight(player, new Enemy("Shadow Sprite Wave", 100), spriteQuestions);

        System.out.println("\nYou unlocked the spell: Lightning Strike!");
        player.addXp(30);

        System.out.println("\nObstacle Gauntlet begins!");
        System.out.println("Moving platforms, bouncing magical balls, and rapid questions block your way.");
        askQuestionsFromDatabase(24, 20);

        System.out.println("\nA random Shadow Ambush appears!");
        System.out.println("You must answer quickly or take damage.");
        askQuestionsFromDatabase(25, 20);

        System.out.println("\nThe gym arena slowly returns to normal.");
        System.out.println("Teacher: You've conquered the Cursed Gymnasium... barely.");
        System.out.println("Teacher: Your mind and reflexes are ready for the Digital Computer Lab.");

        player.addXp(120);
        player.addGold(90);

        playerDAO.updatePlayerStats(player);

        System.out.println("\n===== LEVEL 4 COMPLETE =====");
        player.displayStats();

        System.out.println("\nDo you want to continue to Level 5: Digital Computer Lab?");
        System.out.print("Type Y for yes or N for no: ");
        String next = sc.nextLine();

        if (next.equalsIgnoreCase("Y")) {
            startLevel5();
        } else {
            System.out.println("Progress saved. You may continue next time.");
        }
    }

    // ================= LEVEL 5 =================
    public void startLevel5() {
        showComputerLabArt();

        StoryAnimator.animate("DIGITAL COMPUTER LAB");

        QuestionDAO questionDAO = new QuestionDAO();
        BattleManager battleManager = new BattleManager();
        PlayerDAO playerDAO = new PlayerDAO();

        System.out.println("\nYou enter the Digital Computer Lab...");
        System.out.println("The monitors flicker with strange green symbols.");
        System.out.println("Glitched monsters crawl out of broken screens.");
        System.out.println("Teacher: This place is corrupted by broken logic and unstable code.");
        System.out.println("Teacher: Use your mind. Debug the magic. Break the curse.");

        System.out.println("\nGlitched monsters attack!");
        System.out.println("You must answer programming questions to activate Code Break.");

        List<Question> glitchQuestions = questionDAO.getQuestionsByEventId(28);
        battleManager.fight(player, new Enemy("Glitched Monster Pack", 120), glitchQuestions);

        System.out.println("\nYou unlocked special ability: Code Break!");
        player.addXp(40);

        System.out.println("\nCode Break Challenge begins.");
        System.out.println("Answer the programming questions to stabilize the lab.");
        askQuestionsFromDatabase(29, 20);

        System.out.println("\nThe lab suddenly transforms into a Forbidden Chamber simulation.");
        System.out.println("Illusion enemies appear from every direction.");
        System.out.println("Teacher: Stay alert. These illusions are faster and stronger.");

        List<Question> illusionQuestions = questionDAO.getQuestionsByEventId(30);
        battleManager.fight(player, new Enemy("Shadow Illusions", 150), illusionQuestions);

        System.out.println("\nYou unlocked spell: Arcane Nova!");
        player.addXp(50);

        System.out.println("\nYou enter the Labyrinth Puzzle Room.");
        System.out.println("Each corridor is blocked by a sequence of questions.");
        askQuestionsFromDatabase(31, 25);

        System.out.println("\nMini Boss: Corrupted Scholar Trio appears!");
        System.out.println("Each scholar tests a different subject: Math, Logic, and Science.");
        System.out.println("You must defeat them with consecutive correct answers.");

        List<Question> scholarQuestions = questionDAO.getQuestionsByEventId(32);
        battleManager.fight(player, new Enemy("Corrupted Scholar Trio", 200), scholarQuestions);

        System.out.println("\nThe Corrupted Scholar Trio fades away.");
        System.out.println("You unlocked ultimate spell: Judgment of Knowledge!");

        player.addXp(160);
        player.addGold(120);

        playerDAO.updatePlayerStats(player);

        System.out.println("\n===== LEVEL 5 COMPLETE =====");
        player.displayStats();

        System.out.println("\nDo you want to continue to the Final Boss: Forgotten Headmaster?");
        System.out.print("Type Y for yes or N for no: ");
        String next = sc.nextLine();

        if (next.equalsIgnoreCase("Y")) {
            startFinalBoss();
        } else {
            System.out.println("Progress saved. You may continue next time.");
        }
    }

    // ================= FINAL BOSS =================
    public void startFinalBoss() {
        AsciiArt.showFinalBossRoom();

        StoryAnimator.animate("FINAL BOSS: FORGOTTEN HEADMASTER");

        QuestionDAO questionDAO = new QuestionDAO();
        BattleManager battleManager = new BattleManager();
        PlayerDAO playerDAO = new PlayerDAO();

        System.out.println("\nYou step into the Final Chamber...");
        System.out.println("The room pulses with dark magic.");
        System.out.println("Questions appear in the air as glowing runes.");
        System.out.println("Teacher: This is it. Every spell, every ounce of knowledge, every reflex will be tested.");
        System.out.println("Teacher: There is no margin for error.");

        System.out.println("\nThe Forgotten Headmaster appears.");
        System.out.println("He raises his hand and summons Shadowed Knowledge.");

        System.out.println("\n===== PHASE 1: SHADOWED KNOWLEDGE ASSAULT =====");
        List<Question> phaseOneQuestions = questionDAO.getQuestionsByEventId(35);
        battleManager.fight(player, new Enemy("Shadow Minions and Knowledge Wraiths", 180), phaseOneQuestions);

        System.out.println("\nThe boss HP bar is revealed.");
        System.out.println("The floor breaks apart and becomes a maze of floating bookshelves.");

        System.out.println("\n===== PHASE 2: LABYRINTH OF KNOWLEDGE =====");
        askQuestionsFromDatabase(36, 30);

        System.out.println("\nYou unlocked Master Spell: Knowledge Rebirth!");
        System.out.println("The Headmaster grows furious.");

        System.out.println("\n===== PHASE 3: HEADMASTER DUEL =====");
        System.out.println("The Headmaster uses Knowledge Barrage, Logic Trap, and Reflex Shock.");

        List<Question> phaseThreeQuestions = questionDAO.getQuestionsByEventId(37);
        battleManager.fight(player, new Enemy("Forgotten Headmaster", 300), phaseThreeQuestions);

        System.out.println("\nThe Forgotten Headmaster falls.");
        System.out.println("The Final Crystal of Knowledge rises into the air.");
        System.out.println("The Academy begins to restore itself.");

        player.addXp(300);
        player.addGold(250);

        playerDAO.updatePlayerStats(player);

        showEnding();

        System.out.println("\n===== FINAL PLAYER STATS =====");
        player.displayStats();
    }

    // ================= ENDING SYSTEM =================
    private void showEnding() {
        System.out.println("\n===== ENDING =====");

        int hp = player.getHP();
        int correct = player.getCorrect();
        int wrong = player.getWrong();

        System.out.println("HP Remaining: " + hp);
        System.out.println("Correct Answers: " + correct);
        System.out.println("Wrong Answers: " + wrong);

        if (hp > 80 && correct >= 20 && wrong < 5) {
            System.out.println("\nPERFECT ENDING");
            System.out.println("The Academy is fully restored.");
            System.out.println("You unlock the Secret Library and Rare Artifacts.");
            System.out.println("Knowledge Rebirth becomes Ultimate Knowledge Rebirth.");
            System.out.println("You become the Legendary Spellbearer of Arcane Academy.");
        } else if (hp > 50 && correct >= 12 && wrong < 10) {
            System.out.println("\nGOOD ENDING");
            System.out.println("The Headmaster is defeated.");
            System.out.println("The Academy is mostly restored.");
            System.out.println("Some secrets remain locked, but the students are safe.");
        } else {
            System.out.println("\nBAD ENDING");
            System.out.println("You survive, but the Academy remains partly corrupted.");
            System.out.println("Some knowledge is lost, and the darkness may return.");
        }
    }

    // ================= HELPER METHOD =================
    private void askQuestionsFromDatabase(int eventId, int wrongDamage) {
        QuestionDAO questionDAO = new QuestionDAO();

        List<Question> questions = questionDAO.getQuestionsByEventId(eventId);

        if (questions.isEmpty()) {
            System.out.println("No questions found for this event.");
            return;
        }

        for (Question q : questions) {
            q.display();

            System.out.print("Answer A/B/C: ");
            String ans = sc.nextLine();

            if (q.checkAnswer(ans)) {
                System.out.println("Correct!");
                player.addCorrect();
            } else {
                System.out.println("Wrong!");
                player.takeDamage(wrongDamage);
                player.addWrong();
                System.out.println("You took " + wrongDamage + " damage.");
            }

            if (player.getHP() <= 0) {
                System.out.println("\nYou have run out of HP!");
                System.out.println("GAME OVER");
                System.exit(0);
            }
        }
    }

    private void showLevel4Art() {
        System.out.println("\n[CURSED GYMNASIUM]");
        System.out.println("+------------------------------------------------+");
        System.out.println("|              MOVING PLATFORMS                 |");
        System.out.println("|       ___        ___        ___        ___     |");
        System.out.println("|      |___|      |___|      |___|      |___|    |");
        System.out.println("|                                                |");
        System.out.println("|        Shadow Sprites rush around you!         |");
        System.out.println("|                                                |");
        System.out.println("|       Answer fast or take heavy damage.        |");
        System.out.println("+------------------------------------------------+");
    }

    private void showComputerLabArt() {
        System.out.println("\n[DIGITAL COMPUTER LAB]");
        System.out.println("+------------------------------------------------+");
        System.out.println("|   _______        _______        _______        |");
        System.out.println("|  |  PC  |       |  PC  |       |  PC  |       |");
        System.out.println("|  |______|       |______|       |______|       |");
        System.out.println("|                                                |");
        System.out.println("|       Glitched monsters crawl from screens.    |");
        System.out.println("|                                                |");
        System.out.println("|             CODE BREAK ACTIVATED              |");
        System.out.println("+------------------------------------------------+");
    }
}