package Pokemon;
import java.io.Serializable;

public class pokemonData implements Serializable {

    private String id;
    private String name;
    private String type;
    private String level;
    private String weight;
    private String ability;

    public pokemonData(String id, String name, String type, String level, String weight, String ability) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.level = level;
        this.weight = weight;
        this.ability = ability;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getLevel() { return level; }
    public String getWeight() { return weight; }
    public String getAbility() { return ability; }
}
