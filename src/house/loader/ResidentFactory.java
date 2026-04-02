package house.loader;

import resident.*;

public class ResidentFactory {

    public static Resident createResident(String name, int age, String type, int hoursTillHungry) {
        switch(type) {
            case "DAD": return new Dad(name, age, hoursTillHungry);
            case "MOM": return new Mom(name, age, hoursTillHungry);
            case "SON": return new Son(name, age, hoursTillHungry);
            case "DAUGHTER": return new Daughter(name, age, hoursTillHungry);
            default: throw new IllegalArgumentException("Unknown resident type: " + type);
        }
    }
}
