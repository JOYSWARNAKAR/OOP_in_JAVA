class Player{
    private String name;
    private int health;

    Player(String name, int health){
        this.name = name;
        this.health = health;
    }

    String getName() {
        return name;
    }
    int getHealth() {
        return health;
    }

    void setHealth(int newHealth){
        if(newHealth < 0 || newHealth > 1000){
            System.out.println("Invalid health : " + newHealth);
            return;
        }
        this.health = newHealth;
    }

    void heal(int amountOfRecovery){
        setHealth(health + amountOfRecovery);
    }
}

public class PlayerHealth {
    static void main() {
        Player player1 = new Player("Ronaldo", 900);

        System.out.println("Name of player : " + player1.getName());
        System.out.println("Health of player : " + player1.getHealth());

        player1.setHealth(12000);
        player1.setHealth(950);

        System.out.println("Player 1 health : " + player1.getHealth());

        player1.heal(10);

        System.out.println("Player 1 health : " + player1.getHealth());


    }
}
