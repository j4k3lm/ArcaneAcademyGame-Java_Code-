import java.util.*;

public class Player {
    private int id;
    private String name;
    private String email;
    private String password;
    private int hp;
    private int mana;
    private int maxHp;
    private int maxMana;
    private int xp;
    private int gold;
    private int correct = 0;
    private int wrong = 0;

    private Inventory inventory = new Inventory();
    private List<Spell> spells = new ArrayList<>();

    public Player(int id, String name, String email, String password,
                  int xp, int gold, int hp, int mana, int maxHp, int maxMana) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.xp = xp;
        this.gold = gold;
        this.hp = hp;
        this.mana = mana;
        this.maxHp = maxHp;
        this.maxMana = maxMana;

        spells.add(new Spell("Arcane Bolt", 10, 25));
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getHP() {
        return hp;
    }

    public int getMana() {
        return mana;
    }

    public int getXp() {
        return xp;
    }

    public int getGold() {
        return gold;
    }

    public int getCorrect() {
        return correct;
    }

    public int getWrong() {
        return wrong;
    }

    public List<Spell> getSpells() {
        return spells;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void takeDamage(int dmg) {
        hp -= dmg;

        if (hp < 0) {
            hp = 0;
        }
    }

    public void heal(int amount) {
        hp += amount;

        if (hp > maxHp) {
            hp = maxHp;
        }
    }

    public void useMana(int cost) {
        mana -= cost;

        if (mana < 0) {
            mana = 0;
        }
    }

    public void addXp(int amount) {
        xp += amount;
    }

    public void addGold(int amount) {
        gold += amount;

        if (gold < 0) {
            gold = 0;
        }
    }

    public void addCorrect() {
        correct++;
    }

    public void addWrong() {
        wrong++;
    }

    public void displayStats() {
        System.out.println("\n===== PLAYER STATS =====");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("XP: " + xp);
        System.out.println("Gold: " + gold);
        System.out.println("HP: " + hp + "/" + maxHp);
        System.out.println("Mana: " + mana + "/" + maxMana);
        System.out.println("Correct Answers: " + correct);
        System.out.println("Wrong Answers: " + wrong);
    }
}