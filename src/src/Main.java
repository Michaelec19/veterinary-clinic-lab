public class Main {
    public static void main(String[] args) {
        System.out.println("=== PET CLINIC PROFILES ===");
        Dog dog = new Dog("Max", 3, "Carlos", false, false, "Husky");
        Cat cat = new Cat("Grenth", 5, "Michael", false, true, true);

        System.out.println("=== VACCINE REGISTRATION: DOG ===");
        dog.registerVaccine("Rabies");
        dog.registerVaccine("Parvovirus");


        System.out.println("\n=== VACCINE REGISTRATION: CAT ===");
        cat.registerVaccine("Feline Leukemia");

        System.out.println("\n=== UPDATED PROFILES ===");
        dog.profile();

        System.out.println("\n-----------------------------------\n");

        cat.profile();
    }
}