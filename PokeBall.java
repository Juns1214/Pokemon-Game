import java.util.Random;

public class PokeBall {
    private String name;
    private double catchrate;
    
    public PokeBall(String name, double catchRate) {
        this.name = name;
        this.catchrate = catchRate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCatchrate() {
        return catchrate;
    }

    public void setCatchrate(double catchrate) {
        this.catchrate = catchrate;
    }
    
    public boolean catchPokemon() {
        return catchrate >= new Random().nextDouble();
    }

    public void CatchingPokemon() {
        if (catchPokemon()) {
            System.out.println("Congratulations! You caught the Pokemon!");
        } else {
            System.out.println("Oh no! The Pokemon escaped!");
        }
    }
    
    
}
