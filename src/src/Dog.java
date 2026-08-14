public class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String ownerName, boolean vaccinated, boolean insurable, String breed) {
        super(name, age, ownerName, 45000 + (age * 3000), vaccinated, insurable);
        this.breed = breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    @Override
    public void profile() {
        super.profile();
        System.out.println("Species: Dog");
        System.out.println("Breed: " + breed);
    }
}