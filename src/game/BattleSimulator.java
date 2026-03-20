package game;

public class BattleSimulator {

    public String simulateBattle(Hero hero, Enemy enemy) {
        int heroPower = hero.getAttack() + hero.getDefense() + hero.getMagic() + hero.getSpeed();
        int enemyPower = enemy.getAttack() + enemy.getDefense() + enemy.getHealth() / 5;

        String winner;
        if (heroPower >= enemyPower) {
            winner = hero.getName();
        } else {
            winner = enemy.getName();
        }

        return "{"
                + "\"heroName\":\"" + hero.getName() + "\","
                + "\"heroDescription\":\"" + hero.getDescription() + "\","
                + "\"heroHealth\":" + hero.getHealth() + ","
                + "\"heroAttack\":" + hero.getAttack() + ","
                + "\"heroDefense\":" + hero.getDefense() + ","
                + "\"heroMagic\":" + hero.getMagic() + ","
                + "\"heroSpeed\":" + hero.getSpeed() + ","
                + "\"enemyName\":\"" + enemy.getName() + "\","
                + "\"winner\":\"" + winner + "\""
                + "}";
    }
}
