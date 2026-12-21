package first_time;

public class Main {
    public static void main(String[] args) {

        // Introduction
        System.out.println("Hello, World!");
        System.out.println("I am learning Java!");
        System.out.println("This is my first Java program.");

        // Player Stats
        String playerName = "Daemon";
        int playerLevel = 1;
        int playerHealth = 100;
        int playerStrength = 10;
        double movementSpeed = 5.5;
        boolean isAlive = true;
        char classRank = 'S';

        // Player Information
        String playerInfo = "Player Info: " + playerName
                + ", Level: " + playerLevel
                + ", Health: " + playerHealth
                + ", Strength: " + playerStrength
                + ", Speed: " + movementSpeed
                + ", Alive: " + isAlive
                + ", Rank: " + classRank;

        // Enemy Stats
        String enemyName = "Goblin";
        int enemyLevel = 2;
        int enemyHealth = 50;
        int enemyStrength = 5;
        double enemyMovementSpeed = 3.0;
        boolean enemyIsAlive = true;
        char enemyClassRank = 'C';

        // Enemy Information
        String enemyInfo = "Enemy Info: " + enemyName
                + ", Level: " + enemyLevel
                + ", Health: " + enemyHealth
                + ", Strength: " + enemyStrength
                + ", Speed: " + enemyMovementSpeed
                + ", Alive: " + enemyIsAlive
                + ", Rank: " + enemyClassRank;

        // Display Character Information
        System.out.println(playerInfo);
        System.out.println(enemyInfo);

        // Combat System
        enemyHealth -= playerStrength;

        // Combat Results
        System.out.println("Remaining Enemy Health: " + enemyHealth);
    }
}