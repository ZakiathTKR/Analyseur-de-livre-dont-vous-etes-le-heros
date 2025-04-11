package analysis;

/**
 * classe représentant un monstre. 
 */
public class Monster {
    private String type; // type de monstre
    private int cleverness; // habileté du monstre
    private int strength; // endurance du monstre

    public Monster(String type, int cleverness, int strength ){
        this.type = type; 
        this.cleverness = cleverness;
        this.strength = strength;
    }

    /**
     * Methode retournant le type de monstre. 
     * @return type, de type string, le type de monstre
     */
    public String getMonsterType() {
        return this.type;
    }

    /**
     * Permet de connaitre le niveau d'habilete du demon
     * @return le niveau d'habileté de type int
     */
    public int getMonsterCleverness() {
        return this.cleverness;
    }

    /**
     * Permet de connaitre le niveau d'endurance du monstre 
     * @return le niveau d'endurance, de type int
     */
    public int getMonsterStrength() {
        return this.strength;
    }

    @Override
    public String toString() {
        return this.type + " - Habileté : " + this.cleverness + " et  Endurance : " + this. strength;
    }
    
}
