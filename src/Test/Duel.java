package Test;

import P.*;

public class Duel {

    public static void main(String[] args) {

        // создаём случайных героев
        Warrior warrior = Warrior.generateRandomWarrior();
        Warrior warrior2 = Warrior.generateRandomWarrior();
        Wizard wizard = Wizard.generateRandomWizard();

        Hero hero = warrior;
        Hero enemy = warrior2;

        System.out.println("=============== START WALKI ===============");
        System.out.println("Bohater 1: " + hero);
        System.out.println("Bohater 2: " + enemy);
        System.out.println("===========================================");

        int round = 1;

        while (hero.isAlive() && enemy.isAlive()) {

            System.out.println("\n================ ROUND " + round + " ================");
            System.out.println(hero);
            System.out.println(enemy);
            System.out.println("=========================================");

            // атака героя
            hero.attack(enemy);

            if (!enemy.isAlive()) break;

            sleep(800);

            // атака врага
            enemy.attack(hero);

            if (!hero.isAlive()) break;

            sleep(800);

            // 🔥 КАЖДЫЕ 2 РАУНДА — ОТДЫХ
            if (round % 3 == 0) {
                System.out.println("\n===== ODPOSZYNEK (REST) =====");

                System.out.println(hero.getName() + " odpoczywa...");
                hero.rest();

                System.out.println(enemy.getName() + " odpoczywa...");
                enemy.rest();

                System.out.println("----- Po rest -----");
                System.out.println(hero);
                System.out.println(enemy);
                System.out.println("============================");
            }

            round++;
        }

        System.out.println("\n=============== ZWYCIĘŻCA ===============");

        if (hero.isAlive()) {
            System.out.println(hero.getName() + " wygrał walkę!");
        } else {
            System.out.println(enemy.getName() + " wygrał walkę!");
        }

        System.out.println("==========================================");
    }

    private static void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }
}