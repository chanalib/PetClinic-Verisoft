package org.petclinic.models;

import java.util.ArrayList;
import java.util.List;

public class PetClinic {
    public static void main(String[] args) {
        // יצירת רשימת חיות המחמד
        List<Pet> pets = new ArrayList<>();
        pets.add(new Dog("Rex", 3, "Labrador"));
        pets.add(new Cat("Mimi", 2, "White"));


        // יצירת וטרינרים
        Veterinarian generalVet = new GeneralVeterinarian("Dr. Green");
        Veterinarian specialistVet = new SpecialistVeterinarian("Dr. Brown", "Surgery");

        // בדיקה של כל חיה ע"י שני סוגי הווטרינרים
        for (Pet pet : pets) {
            System.out.println(generalVet.getName() + " examines " + pet.getName() + ": " + generalVet.examinePet(pet));
            System.out.println(specialistVet.getName() + " examines " + pet.getName() + ": " + specialistVet.examinePet(pet));
            System.out.println();
        }
    }
}
