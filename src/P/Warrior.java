package P;
import java.util.Random;

public class Warrior extends Hero {
    private static final Random randomizer = new Random();

    public Warrior(String name, int maxHp, int maxStrength) {
        super(name, maxHp, maxStrength);
    }

    public static Warrior generateRandomWarrior() {
        String[] names = {"Ivan", "Stepan", "Oleg", "Sergey", "Artem"};
        String randomNames = names[randomizer.nextInt(names.length)];
        int minHp = 120;
        int maxHp = 200;
        int hp = randomizer.nextInt(maxHp - minHp + 1) + minHp;

        int minStr = 25;
        int maxStr = 50;

        int strength = maxStr - (hp - minHp) * (maxStr - minStr) / (maxHp - minHp);

        return new Warrior(randomNames, hp, strength);}

    @Override
    public void attack(Hero enemy) {
        if (!isAlive()) {
            System.out.println(getName() + " jest martwy...");
            return;
        }
        int roll = randomizer.nextInt(100);
        if (roll < 70) {
            baseAttack(enemy);
        } else if (roll < 90) {
            specialAttack(enemy);
        } else {
                System.out.println(getName() + " Missed");
            }
        }


    @Override
    protected void baseAttack(Hero enemy) {
        int damage = getStrength() + randomizer.nextInt(6);
        System.out.println("Warrion " + getName() + " attacking enemy " + enemy.getName() + " and deals " + damage + " damage.");
        enemy.takeDamage(damage);
    }

    @Override
    protected void specialAttack(Hero enemy) {
        int damage = (int)(getStrength() * 1.75) + randomizer.nextInt(6);
        System.out.println("Crit damage! Warrior " + getName() + " deal " + damage + " damage.");
        enemy.takeDamage(damage);
    }
    @Override
    protected boolean dodge() {
        return randomizer.nextInt(100) < 10;
    }
    @Override
    public void rest() {
        super.rest();
        System.out.println("Warrior " + getName() + " resting and heals 30% of max hp");
    }

    @Override
    public String toString(){
        return getName() + " HP " + getHp() + "/" + getMaxHp()
                + " Str: " + getStrength()
                + " Exp: " + getExp() + ".";
    }
}