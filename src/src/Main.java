public class Main {
    public static void main(String[] args) {
        System.out.println("=== PET CLINIC PROFILES ===");

        Cat cat = new Cat("Grenth", 5, "Michael", true, true, true);
        cat.profile();


        Dog dog = new Dog("Max", 3, "Carlos", true, false, "Husky");
        dog.profile();


        Bird bird = new Bird("Piolín", 1, "Laura", false, false, 50.0);
        bird.profile();
    }
}