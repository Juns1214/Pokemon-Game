import java.util.Random;

public class Battle {
	private Pokemon TrainerPokemon;
    private Pokemon WildPokemon;
    private boolean zMoveUsed = false;

    public Battle(Pokemon userPokemon, Pokemon wildPokemon) {
        this.TrainerPokemon = userPokemon;
        this.WildPokemon = wildPokemon;
    }
    
    public void useZMove() {
        System.out.println(TrainerPokemon.getName() + " is using Z-Move!");
       
    }

    public void start() {
        boolean AttacksFirst = new Random().nextBoolean();

        while (TrainerPokemon.getHp() > 0 && WildPokemon.getHp() > 0) {
            if (AttacksFirst) {
                System.out.println(TrainerPokemon.getName() + " attacks first!");
                attack(TrainerPokemon, WildPokemon);
            } else {
                System.out.println(TrainerPokemon.getName() + " attacks first!");
                attack(WildPokemon, TrainerPokemon);
            }

            if (TrainerPokemon.getHp() <= 0) {
                System.out.println("You Lose... Battle over.");
                break;
            } else if (WildPokemon.getHp() <= 0) {
                System.out.println("You Win!! Battle over.");
                break;
            }
            AttacksFirst = !AttacksFirst;
        }
    }

    public void attack(Pokemon attacker, Pokemon defender) {
        int damage;
        int health;

        
        if (attacker.getAngriness() >= 100 && !zMoveUsed) {
            useZMove();
            zMoveUsed = true;
            return; 
        }

        if ("ATTACKER".equals(attacker.getMoveType()) && "DEFENDER".equals(defender.getMoveType())) {
            damage = calculateDamage(attacker, defender);
            health = defender.getHp() - damage;
            defender.setHp(health);
            attacker.increaseAngriness(20);
            System.out.println(attacker.getName() + " attacked " + defender.getName() + " for " + damage + " damage!");
            System.out.println(" ");
        } else if ("DEFENDER".equals(attacker.getMoveType()) && "ATTACKER".equals(defender.getMoveType())) {
            damage = calculateDamage(attacker, defender);
            health = attacker.getHp() - damage;
            attacker.setHp(health);
            attacker.increaseAngriness(15);
            System.out.println(attacker.getName() + " was attacked by " + defender.getName() + " for " + damage + " damage!");
            System.out.println(" ");
        } else if ("DEFENDER".equals(attacker.getMoveType()) && "DEFENDER".equals(defender.getMoveType())) {
            damage = calculateDamage(attacker, defender);
            health = attacker.getHp() - damage;
            attacker.setHp(health);
            attacker.increaseAngriness(10);
            System.out.println(attacker.getName() + " and " + defender.getName() + " are both defending!");
            System.out.println(" ");
        } else if ("ATTACKER".equals(attacker.getMoveType()) && "ATTACKER".equals(defender.getMoveType())) {
            damage = calculateDamage(attacker, defender);
            health = attacker.getHp() - damage;
            attacker.setHp(health);
            attacker.increaseAngriness(10);
            System.out.println(attacker.getName() + " and " + defender.getName() + " are both attacking!");
            System.out.println(" ");
        } else {
            System.out.println("Invalid battle configuration");
        }
        System.out.println(" ");
    }


	private double calculateTypeMultiplier(String attackerType, String defenderType) {
	        switch (attackerType) {
	            case "Fire":
	                switch (defenderType) {
	                    case "Grass":
	                    case "Ice":
	                        return 1.5;
	                    case "Water":
	                        return 0.75;
	                }
	                break;
	
	            case "Water":
	                switch (defenderType) {
	                    case "Fire":
	                        return 1.5;
	                    case "Grass":
	                        return 0.75;
	                }
	                break;
	
	            case "Grass":
	                switch (defenderType) {
	                    case "Water":
	                        return 1.5;
	                    case "Fire":
	                        return 0.75;
	                }
	                break;
	
	            case "Electric":
	                switch (defenderType) {
	                    case "Water":
	                        return 1.5;
	                    case "Grass":
	                        return 0.75;
	                }
	                break;
	
	            case "Ice":
	                switch (defenderType) {
	                    case "Water":
	                        return 1.5;
	                    case "Grass":
	                        return 0.75;
	                }
	                break;
	        }
	
	        return 1.0;
	    }

	public int calculateDamage(Pokemon attacker, Pokemon defender) {
	    int baseDamage = calculateBaseDamage(attacker, defender);
	    double typeMultiplier = calculateTypeMultiplier(attacker.getType(), defender.getType());
	    double criticalMultiplier = calculateCriticalMultiplier();

	    if (attacker.getAngriness() >= 100 && !zMoveUsed) {
	        useZMove();
	        zMoveUsed = true;
	        return calculateZMoveDamage(attacker, defender);
	    }

	    int damage = (int) (baseDamage * typeMultiplier * criticalMultiplier);
        System.out.println("Damage:"+damage);
	    return Math.max(0, damage);
	}

    private int calculateBaseDamage(Pokemon attacker, Pokemon defender) {
        System.out.println("Attacker's Damage:"+attacker.getAttack());
        return (int) Math.max(0, attacker.getAttack() - defender.getDefense() * 0.3); 
    }

    private double calculateCriticalMultiplier() {
        if (new Random().nextInt(100) < 10) {
            return 2.0;
        }
        return 1.0;
    }

    private int calculateZMoveDamage(Pokemon attacker, Pokemon defender) {
        return Math.max(0, 3 * (attacker.getAttack() - defender.getDefense()));
    }
}