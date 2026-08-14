public class Cat extends Animal {
    private boolean isSterilized;

    public Cat(String name, int age, String ownerName, boolean vaccinated, boolean insurable, boolean sterilized) {
        super(name, age, ownerName, 38000, vaccinated, insurable);
        this.isSterilized = sterilized;
    }

    public void setSterilized(boolean sterilized) {
        this.isSterilized = sterilized;
    }

    public boolean isSterilized() {
        return isSterilized;
    }

    @Override
    public void profile() {
        super.profile();
        System.out.println("Species: Cat");
        System.out.println("Sterilized: " + (isSterilized ? "yes" : "no"));
    }
}