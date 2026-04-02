package house.loader;

import house.other.PetBowl;
import org.json.JSONObject;
import resident.*;

public class PetFactory {

    public static Pet createPet(String name, int age, String type, int hoursTillHungry, JSONObject petBowl) {
        switch(type) {
            case "DOG":
                PetBowl dogBowl = new PetBowl(petBowl.getInt("maxFoodPortions"));
                return new Dog(name, age, hoursTillHungry, dogBowl);
            default: throw new IllegalArgumentException("Unknown resident type: " + type);
        }
    }
}
