package P;



public abstract class Hero {

    //POLA
    private String name;
    private int maxHp;
    private int hp;
    private int strength;
    private int exp;

    // KONSTRUKTOR
    public Hero (String name, int maxHp, int maxStrength) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.strength = maxStrength;
        this.exp = 0;

    }
    // GETTERY

    public String getName() {return name;}
    public int getHp(){return hp;}
    protected int getMaxHp(){return maxHp;}
    protected int getStrength(){return strength;}

    public boolean isAlive() {
        return getHp() > 0;
    }

    // Metody Doswiadczenia
    protected int getExp(){
        return exp;
    }
    public void printExp(){
        System.out.printf("Exp: " + exp);
    }

    protected void setExp(int exp){
        this.exp = exp;
    }

    protected void addExp(int xp){
        exp += xp;
    }

    // Metody walki



    public abstract void attack(Hero enemy);

    protected abstract void baseAttack (Hero enemy);

    protected abstract void specialAttack (Hero enemy);

    protected void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }
    protected abstract boolean dodge();

    // Metody leczenia

    public void rest (){
        heal((maxHp*30) / 100);
    }

    protected void heal (int points){
        hp += points;
        if (hp > maxHp) hp = maxHp;
    }
    @Override
    public String toString(){
        return getName() + " HP " + getHp() + "/" + getMaxHp() + " Str: " + getStrength()  + " Exp: " + getExp() + ".";
    }

}