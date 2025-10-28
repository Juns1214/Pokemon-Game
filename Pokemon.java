public class Pokemon{
    private String name;
    private String type;
    private String moveType;
    private String grade;
    private String Zmove;
    private String collection_num;
    private int hp;
    private int attack;
    private int defense;
    private int angriness;

   
    public Pokemon(String name, String type, String moveType, String grade, String Zmove, String collection_num, int hp, int attack, int defense, int angriness) {
        this.name = name;
        this.type = type;
        this.moveType = moveType;
        this.grade = grade;
        this.Zmove = Zmove;
        this.collection_num = collection_num;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.angriness = angriness;
    }
    

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getMoveType() {
		return moveType;
	}

	public void setMoveType(String moveType) {
		this.moveType = moveType;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getZmove() {
		return Zmove;
	}

	public void setZmove(String zmove) {
		Zmove = zmove;
	}

	public String getCollection_num() {
		return collection_num;
	}

	public void setCollection_num(String collection_num) {
		this.collection_num = collection_num;
	}

	public int getHp() {
		return hp;
	}

	public void setHp(int hp) {
		this.hp = hp;
	}

	public int getAttack() {
		return attack;
	}

	public void setAttack(int attack) {
		this.attack = attack;
	}

	public int getDefense() {
		return defense;
	}

	public void setDefense(int defense) {
		this.defense = defense;
	}
	
	public int getAngriness() {
		return angriness;
	}


	public void setAngriness(int angriness) {
		this.angriness = angriness;
	}


	public void increaseAngriness(int amount) {
        this.angriness = Math.min(100, this.angriness + amount);
    }
	
	public void restoreHp() {
        if ("Pikachu".equals(this.getName())) {
            this.setHp(50);
        } else if ("Charizard".equals(this.getName())) {
            this.setHp(80);
        }
    }


	public String toString() {
		return "Pokemon [name=" + name + ", type=" + type + ", moveType=" + moveType + ", grade=" + grade + ", Zmove="
				+ Zmove + ", collection_num=" + collection_num + ", hp=" + hp + ", attack=" + attack + ", defense="
				+ defense + ", angriness=" + angriness + "]";
	}		

}
	