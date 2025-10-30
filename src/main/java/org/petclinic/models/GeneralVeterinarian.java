    package org.petclinic.models;

    public class GeneralVeterinarian implements Veterinarian {

        private String name;

        public GeneralVeterinarian(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String examinePet(Pet pet) {
            return name + " examines " + pet.getName() + ": general checkup.";
        }

        @Override
        public String toString() {
            return "General Veterinarian: " + name;
        }
    }
