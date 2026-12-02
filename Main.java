public class Main {

    public static void main(String[] args) {
        Class warrior = new Warrior("Warrior", "Sword", 15);
        Class mage = new Mage("Mage", "Staff", 3);
        Class rogue = new Rogue("Rogue", "Knife", 10);
        System.out.println("There are currently " + Class.getPlayerCount() + " players online.");
        battle(warrior);
        battle(mage);
        battle(rogue);
    }

    public static void battle(Class c) {
        System.out.println("--------------- " + c.getClassName() + " ---------------");
        c.attack();
        c.useAbility();
        c.useAbility();
        c.attack();
        c.useAbility();
        c.useAbility();
        c.useAbility();
    }
}