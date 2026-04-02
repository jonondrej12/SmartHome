package house.other;

import resident.Pet;
import resident.Resident;

public class PetBowl {
    private int maxFoodPortions;
    private transient int foodPortions;

    public PetBowl(int maxFoodPortions) {
        this.maxFoodPortions = maxFoodPortions;
    }

    public boolean eatFood(Pet pet){
        if(foodPortions > 0){
            foodPortions--;
            System.out.println(pet.getName() + " has eaten from bowl.");
            return true;
        }
        else{
            System.out.println("Pet bow empty");
            return false;
        }
    }


    public void refill(Resident resident){
        foodPortions = maxFoodPortions;
        System.out.println(resident.getName() + " has filled pet bowl.");
    }
}
