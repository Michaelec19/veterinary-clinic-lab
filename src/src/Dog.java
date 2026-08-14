public class Dog extends Animal implements Vaccinable{
    private String breed;
    private int vaccinesCount = 0;

    public Dog(String name, int age, String ownerName, boolean vaccinated, boolean insurable, String breed) {
        super(name, age, ownerName, 45000 + (age * 3000), vaccinated, insurable);
        this.breed = breed;

        if (vaccinated) {
            this.vaccinesCount = 1;
        }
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
        System.out.println("Vaccines Applied: " + getVaccinesCount());
    }

    @Override
    public void registerVaccine(String vaccineName) {
        this.vaccinesCount += 1;
        this.setVaccinated(true);
        System.out.println("Vaccinated: " + vaccineName + " to " + this.getName());
    }

    @Override
    public int getVaccinesCount() {
        return this.vaccinesCount;
    }
}