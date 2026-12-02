public abstract class Class {
    private final String className;
    private final String starterWeapon;
    private int damage;
    private static int playerCount = 0;

    public Class(String className, String starterWeapon, int damage) {
        this.className = className;
        this.starterWeapon = starterWeapon;
        this.damage = damage;
        playerCount = playerCount + 1;
    }

    public static int getPlayerCount() {
        return playerCount;
    }
    
    public String getClassName() {
        return className;
    }

    public int getDamage() {
        return damage;
    }

    public void attack() {
        System.out.println(className + " makes an attack with " + starterWeapon + " and deals " + damage + " damage!");
    }

    public abstract void useAbility();
}
