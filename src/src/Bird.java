public class Bird extends Animal {
    private double weight;

    public Bird(String name, int age, String ownerName, boolean vaccinated, boolean insurable, double weight) {
        super(name, age, ownerName, 28000 + (weight * 100), vaccinated, insurable);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public void profile() {
        super.profile();
        System.out.println("Species: Bird");
        System.out.println("Weight: " + weight + " gr");
    }
}