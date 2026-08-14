public class Cat extends Animal implements Vaccinable{
    private boolean isSterilized;
    private int vaccinesCount = 0;
    private String insuranceId;


    public Cat(String name, int age, String ownerName, boolean vaccinated, boolean sterilized, String insuranceId) {
        super(name, age, ownerName, 38000, vaccinated, sterilized);
        this.isSterilized = sterilized;

        if (vaccinated) {
            this.vaccinesCount = 1;
        }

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