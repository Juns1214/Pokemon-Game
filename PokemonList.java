import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PokemonList {
    private ArrayList<Pokemon> pokemonList;
    private ArrayList<PokeBall> pokeBallList;
    private ArrayList<Game_Items> gameItemsList;

    public PokemonList() {
        this.pokemonList = new ArrayList<>();
        this.pokeBallList = new ArrayList<>();
        this.gameItemsList = new ArrayList<>();

        Pokemon Pikachu = new Pokemon("Pikachu", "Electric", "ATTACKER", "A", "Catastropika", "001", 50, 10, 20, 0);
        Pokemon Charizard = new Pokemon("Charizard","Fire","ATTACKER","S","Flamethrower", "002", 80, 15, 20, 0);
        Pokemon Snorlax = new Pokemon("Snorlax","Normal","DEFENDER","S","Pulverizing Pancake", "003", 100, 10, 20, 0);
        Pokemon Blastoise = new Pokemon("Blastoise", "Water", "ATTACKER", "A", "Hydro Cannon", "004", 75, 18, 22, 0);
        Pokemon Bulbasaur = new Pokemon("Bulbasaur", "Grass", "DEFENDER", "B", "Bloom Doom", "005", 45, 8, 15, 0);
        Pokemon Lapras = new Pokemon("Lapras", "Ice", "DEFENDER", "A", "Subzero Slammer", "006", 90, 12, 25, 0);
        Pokemon Jolteon = new Pokemon("Jolteon", "Electric", "ATTACKER", "B", "Thunderbolt Blitz", "007", 60, 14, 18, 0);
        Pokemon Vaporeon = new Pokemon("Vaporeon", "Water", "DEFENDER", "A", "Aqua Tail", "008", 70, 10, 22, 0);
        Pokemon Venusaur = new Pokemon("Venusaur", "Grass", "ATTACKER", "S", "Solar Beam", "009", 80, 20, 18, 0);
        Pokemon Articuno = new Pokemon("Articuno", "Ice", "ATTACKER", "A", "Ice Beam Barrage", "010", 85, 16, 20, 0);
        Pokemon Ninetales = new Pokemon("Ninetales", "Fire", "ATTACKER", "B", "Fire Blast Fury", "011", 65, 18, 15, 0);
        Pokemon Blizzlord = new Pokemon("Blizzlord", "Ice", "DEFENDER", "S", "Blizzard Barricade", "012", 95, 10, 25, 0);
        Pokemon Pyrorex = new Pokemon("Pyrorex", "Fire", "DEFENDER", "B", "Inferno Shield", "013", 75, 12, 18, 0);
        Pokemon Zapstrike = new Pokemon("Zapstrike", "Electric", "ATTACKER", "A", "Thunder Shockwave", "014", 70, 16, 16, 0);
        Pokemon Swampert = new Pokemon("Swampert", "Water", "ATTACKER", "A", "Muddy Wave", "015", 85, 22, 18, 0);
        Pokemon Leafeon = new Pokemon("Leafeon", "Grass", "ATTACKER", "B", "Leaf Blade Barrage", "016", 70, 20, 15, 0);
        Pokemon Glaceon = new Pokemon("Glaceon", "Ice", "DEFENDER", "A", "Frost Shield", "017", 80, 12, 22, 0);
        Pokemon Magmaraptor = new Pokemon("Magmaraptor", "Fire", "ATTACKER", "S", "Lava Storm", "018", 90, 24, 20, 0);
        Pokemon Empoleon = new Pokemon("Empoleon", "Water", "DEFENDER", "A", "Aqua Jet Shield", "019", 85, 14, 24, 0);
        Pokemon Electivire = new Pokemon("Electivire", "Electric", "ATTACKER", "S", "Thunderstorm Fury", "020", 75, 26, 16, 0);

        addPokemon(Pikachu);
        addPokemon(Charizard);
        addPokemon(Snorlax);
        addPokemon(Blastoise);
        addPokemon(Bulbasaur);
        addPokemon(Lapras);
        addPokemon(Jolteon);
        addPokemon(Vaporeon);
        addPokemon(Venusaur);
        addPokemon(Articuno);
        addPokemon(Ninetales);
        addPokemon(Blizzlord);
        addPokemon(Pyrorex);
        addPokemon(Zapstrike);
        addPokemon(Swampert);
        addPokemon(Leafeon);
        addPokemon(Glaceon);
        addPokemon(Magmaraptor);
        addPokemon(Empoleon);
        addPokemon(Electivire);

        PokeBall Pokeball = new PokeBall("Pokeball",0.3);
        PokeBall Greatball = new PokeBall("Greatball",0.45);
        PokeBall Ultraball = new PokeBall("Ultraball",0.68);
        PokeBall Masterball = new PokeBall("Masterball",1.00);
        
        addPokeBall(Pokeball);
        addPokeBall(Greatball);
        addPokeBall(Ultraball);
        addPokeBall(Masterball);
        
        Game_Items Gold = new Game_Items ("Gold","Rare ore in this game.");
        Game_Items Mystery_Egg = new Game_Items ("Mystery_Egg","Might be hatch anytime.");
        Game_Items Gold_Fragment = new Game_Items ("Gold_Fragment","Collect 80 fragment can combine it to a gold.");

        
        addItems(Gold);
        addItems(Mystery_Egg);
        addItems(Gold_Fragment);
    }

    public void addPokemon(Pokemon pokemon) {
        pokemonList.add(pokemon);
    }

    public void addPokeBall(PokeBall pokeBall) {
        pokeBallList.add(pokeBall);
    }
    
    public void addItems(Game_Items items) {
    	gameItemsList.add(items);
    }
    
    
    public List<Pokemon> getRandomPokemons(int numPokemons) {
        Random random = new Random();
        int numPokemonsToRetrieve = Math.min(numPokemons, pokemonList.size());

        List<Pokemon> randomPokemons = new ArrayList<>();
        for (int i = 0; i < numPokemonsToRetrieve; i++) {
            int randomIndex = random.nextInt(pokemonList.size());
            randomPokemons.add(pokemonList.remove(randomIndex));
        }

        return randomPokemons;
    }

    public List<PokeBall> getRandomPokeBalls(int numPokeBalls) {
        Random random = new Random();
        int numBallsToRetrieve = Math.min(numPokeBalls, pokeBallList.size());

        List<PokeBall> randomPokeBalls = new ArrayList<>();
        for (int i = 0; i < numBallsToRetrieve; i++) {
            int randomIndex = random.nextInt(pokeBallList.size());
            randomPokeBalls.add(pokeBallList.remove(randomIndex));
        }

        return randomPokeBalls;
    }

    public List<Game_Items> getRandomItems(int numItems) {
        Random random = new Random();
        int numItemsToRetrieve = Math.min(numItems, gameItemsList.size());

        List<Game_Items> randomItems = new ArrayList<>();
        for (int i = 0; i < numItemsToRetrieve; i++) {
            int randomIndex = random.nextInt(gameItemsList.size());
            randomItems.add(gameItemsList.remove(randomIndex));
        }

        return randomItems;
    }

}
