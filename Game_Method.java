import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game_Method extends PokemonList{
	private static final Scanner scanner = new Scanner(System.in);
    private int token;
    
    public Game_Method() {
    	super();
        caughtPokemon = new ArrayList<>();
    }
    
    List<Pokemon> caughtPokemon = new ArrayList<>();
    List<Game_Items> ItemsList = new ArrayList<>(); 
    
    
    public int getToken() {
		return token;
	}

	public void setToken(int token) {
		this.token = token;
	}

    public void addCaughtPokemon(Pokemon pokemon) {
        caughtPokemon.add(pokemon);
    }

    public void giveStartingPokemon() {
        
        List<Pokemon> randomPokemons = super.getRandomPokemons(2);
        caughtPokemon.addAll(randomPokemons);

        System.out.println("You've obtained new Pokemons:");
        for (Pokemon pokemon : randomPokemons) {
            System.out.println(pokemon.getName() +
                    " (Type: " + pokemon.getType() +
                    ", Move Type: " + pokemon.getMoveType() +
                    ", Grade: " + pokemon.getGrade() +
                    ", HP: " + pokemon.getHp() +
                    ", Angriness: " + pokemon.getAngriness() + ")");
            System.out.println();
        }
    }
    
    public void addItems(Game_Items items) {
        super.addItems(items);
    }
    
    public void displayItems() {
        System.out.println("Available Items: ");
        if (ItemsList.isEmpty()) {
            System.out.println("You don't have any items yet.");
            System.out.println(" ");
        } else {
            for (Game_Items item : ItemsList) {
                System.out.println(item.getName() + ": " + item.getDescription());
                System.out.println(" ");
            }
        }
    }

    public void giveRandomItems(int numItems) {
        
        List<Game_Items> randomItems = super.getRandomItems(numItems);
        ItemsList.addAll(randomItems);

        System.out.println("You've obtained new items:");
        for (Game_Items item : randomItems) {
            System.out.println(item.getName() + ": " + item.getDescription());
            System.out.println(" ");
        }
    }
    
    public void Healing_Pokemon() {
        if (token >= 1) {
            System.out.println("Welcome to the Healing Center!");

            for (Pokemon healedPokemon : caughtPokemon) {
                int maxHp = healedPokemon.getHp();
                healedPokemon.setHp(maxHp);
            }

            System.out.println("Your Pokemon has been healed!");

            System.out.println("Your Pokemon after healing:");
            displayPokemonDetails(caughtPokemon);
            System.out.println(" ");

            token--;
        } else {
            System.out.println("You do not have enough token to visit the Healing Center");
            System.out.println(" ");
        }
    }
    
    public String validatePokemonInput(List<Pokemon> pokemonList, String userInput) {
        if (userInput != null && !userInput.isEmpty()) {
            boolean isValidPokemon = pokemonList.stream()
                    .anyMatch(pokemon -> pokemon.getName().equalsIgnoreCase(userInput));

            if (isValidPokemon) {
                return userInput;
            }
        }

        System.out.println("Invalid selection or no Pokemon chosen. Please choose a valid Pokemon.");
        return null;
    }

    private void displayPokemonDetails(List<Pokemon> pokemonList) {
        for (int i = 0; i < pokemonList.size(); i++) {
            Pokemon pokemon = pokemonList.get(i);
            System.out.println(pokemon.getName() +
                    " (Type: " + pokemon.getType() +
                    ", Move Type: " + pokemon.getMoveType() +
                    ", Grade: " + pokemon.getGrade() +
                    ", HP: " + pokemon.getHp() +
                    ", Attack: " + pokemon.getAttack() +
                    ", Defense: " + pokemon.getDefense() +
                    ", Angriness: " + pokemon.getAngriness() +
                    ", Z-Move: " + pokemon.getZmove() + ")");
        }
    }

	public void displayCaughtPokemon() {
        System.out.println("Caught Pokemons: ");

        if (caughtPokemon.isEmpty()) {
            System.out.println("You haven't caught any Pokemon yet.");
        } else {
            for (Pokemon pokemon : caughtPokemon) {
                System.out.println(pokemon.getName());
                System.out.println(" ");
            }
        }
    }
        
    public boolean catchPokemon() {
        boolean isCatch = false;
        if (token != 0) {
                        
            List<Pokemon> availableList = super.getRandomPokemons(3);
            List<PokeBall> randomPokeballs = super.getRandomPokeBalls(3);

          
            System.out.println("Available Pokemons: ");
            displayPokemonDetails(availableList);

            System.out.println("Enter the name of the pokemon you want to catch (or leave it empty to cancel): ");
            String userInput = scanner.nextLine();

           
            if (!userInput.isEmpty() && availableList.stream().anyMatch(pokemon -> pokemon.getName().equalsIgnoreCase(userInput))) {
                Pokemon chosenPokemon = availableList.stream()
                        .filter(pokemon -> pokemon.getName().equalsIgnoreCase(userInput))
                        .findFirst()
                        .orElse(null);

                for (int i = 0; i < randomPokeballs.size(); i++) {
                    System.out.println((i + 1) + ". " + randomPokeballs.get(i).getName() + " ("
                            + randomPokeballs.get(i).getCatchrate() + ")");
                }
                System.out.println("Choose a pokeball to catch the pokemon: ");
                int chosenPokeball = scanner.nextInt();
                scanner.nextLine();
                
                if (chosenPokeball >= 1 && chosenPokeball <= randomPokeballs.size()) {
                    System.out.println("You have chosen " + randomPokeballs.get(chosenPokeball - 1).getName());
                    if (randomPokeballs.get(chosenPokeball - 1).getCatchrate() >= Math.random()) {
                        System.out.println("You have caught a " + chosenPokemon.getName());
                        addCaughtPokemon(chosenPokemon);
                        isCatch = true;
                        giveRandomItems(1);
                    } else {
                        System.out.println("You have failed to catch the pokemon");
                        isCatch = false;
                    }
                } else {
                    System.out.println("Invalid pokeball selection. Please choose a valid pokeball.");
                    isCatch = false;
                }
            } else {
                System.out.println("Invalid selection or no Pokemon chosen. Please choose a valid Pokemon.");
                isCatch = false;
            }

            token--;
        } else {
            System.out.println("You do not have enough token to catch a Pokemon");
            isCatch = false;
        }
        return isCatch;
    }

    public void battle() {
        if (token >= 2) {
 
            List<Pokemon> wildPokemons = super.getRandomPokemons(2);
            List<Pokemon> userPokemons = new ArrayList<>();

            
            for (Pokemon pokemon : caughtPokemon) {
                if (pokemon != null) {
                    userPokemons.add(pokemon);
                } else {
                    System.out.println("Pokemon not found: ");
                }
            }

            
            System.out.println("Wild Pokemons: ");
            displayPokemonDetails(wildPokemons);

            
            System.out.println("Choose a pokemon to fight with: ");
            String userInput1 = scanner.nextLine();
            
            Pokemon chosenPokemon = null;
            for (Pokemon wildPokemon : wildPokemons) {
                if (wildPokemon.getName().equalsIgnoreCase(userInput1)) {
                    chosenPokemon = wildPokemon;
                    break;
                }
            }

            if (chosenPokemon != null) {
                System.out.println("You have chosen " + chosenPokemon.getName());

                
                System.out.println("Your Pokemons: ");
                displayPokemonDetails(userPokemons);

                
                System.out.println("Choose a pokemon to fight with: ");
                String userInput2 = scanner.nextLine();
               
                Pokemon chosenUserPokemon = null;
                for (Pokemon userPokemon : userPokemons) {
                    if (userPokemon.getName().equalsIgnoreCase(userInput2)) {
                        chosenUserPokemon = userPokemon;
                        break;
                    }
                }

                if (chosenUserPokemon != null) {
                    System.out.println("You have chosen " + chosenUserPokemon.getName());

                    
                    Battle battle = new Battle(chosenUserPokemon, chosenPokemon);
                    battle.start();
                    token -= 2;
                    System.out.println(" ");
                    giveRandomItems(1);
                } else {
                    System.out.println("Invalid selection. Please choose a valid Pokemon.");
                }
            } else {
                System.out.println("Invalid selection. Please choose a valid Pokemon.");
            }
        } else {
            System.out.println("You do not have enough token to battle");
        }
    }

}