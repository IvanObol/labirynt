package P;

import java.util.Random;

public class Wizard extends Hero implements Magic {
    private static final Random randomizer = new Random();
    private int mana;
    private int maxMana;

    public Wizard(String name, int maxHp, int maxStreangth, int maxMana) {


        super(name, maxHp, maxStreangth);
        this.maxMana = maxMana;
        this.mana = maxMana;
    }

    public static Wizard generateRandomWizard() {
        String[] names = {"Ivanio", "Stepanio", "Olegio", "Sergeyio", "Artemio"};
        String randomNames = names[randomizer.nextInt(names.length)];

        int randomHp = randomizer.nextInt(51) + 50;
        int RandomStrength = randomizer.nextInt(16) + 5;
        int RandomMana = randomizer.nextInt(61) + 60;
        return new Wizard(randomNames, randomHp, RandomStrength, RandomMana);
    }

    protected int getMana() {
        return mana;
    }

    protected int getMaxMana() {
        return maxMana;
    }

    protected void castSpell(int cost) {
        mana -= cost;
        if (mana < 0) mana = 0;
    }

    protected boolean canUseSpell(int cost) {
        return mana >= cost;
    }

    @Override
    public void attack(Hero enemy) {
        if (!isAlive()) {
            System.out.println("Wizard " + getName() + " jest martwy...");
            return;
        }
            int roll = randomizer.nextInt(100);
            if (roll < 10) {
                baseAttack(enemy);
            } else if (roll < 70) {
                magicAttack(enemy);
            }
            else if (roll < 90) {
                specialAttack(enemy);
            }
            else {
                    System.out.println(getName() + " Missed");
                }
            }

    @Override
    protected void baseAttack(Hero enemy) {
        int damage = getStrength() + randomizer.nextInt(5);
        System.out.println("Wizard " + getName() + " attacking enemy " + enemy.getName() + " and deals " + damage + " damage.");
        enemy.takeDamage(damage);
    }
    @Override
   public void magicAttack(Hero enemy){
        int cost = 15;
        if (canUseSpell(cost)){
            castSpell(cost);
            System.out.println("Wizard " + getName() + " used fireball into " + enemy.getName() + " and deal " + SPELL);
            enemy.takeDamage(SPELL);
        } else {
            baseAttack(enemy);
            System.out.println("Wizard " + getName() + " dont have enough mana to fireball " + " instead of fireball used physical hit to " + enemy.getName() );

            int regenM = maxMana/4;
            regenerateMana(regenM);
        }

}
    @Override
    protected void specialAttack(Hero enemy) {
        int cost = 30;
        if (!canUseSpell(cost)){
        magicAttack(enemy);
        return;
    }
        castSpell(cost);
        int dmg = (int)(SPELL * 1.5) + randomizer.nextInt(10);
        System.out.println("Wizard " + getName() + " used thunderstrike to " + enemy.getName() + " and deal " + dmg);
        enemy.takeDamage(dmg);
    }
    @Override
    public void rest(){
        super.rest();

        int manaRegen = maxMana / 3;
        regenerateMana(manaRegen);
        System.out.println("Wizard " + getName() + " resting and regenerate " + manaRegen + " mana ");
    }
    public void regenerateMana(int points){
        mana += points;
        if (mana > maxMana) mana = maxMana;
        System.out.println("Wizard " + getName() + " regenerate " + points + " mana ");
    }

    @Override
    protected boolean dodge() {
        return randomizer.nextInt(100) < 25; // 25% chance
    }

    @Override
    public String toString(){
        return getName() + " HP " + getHp() + "/" + getMaxHp()
                + " Str: " + getStrength()
                + " Exp: " + getExp()
                + "[Mana: " + getMana() + "/" + getMaxMana() + "]";
    }
}
