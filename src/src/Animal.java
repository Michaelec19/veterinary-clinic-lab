public class Animal {
    private String name;
    private int age;
    private String ownerName;
    private double appointmentCost;
    private boolean vaccinated;
    private boolean insurable;

    public Animal(){
    }
    public Animal(String name, int age, String ownerName, double appointmentCost, boolean vaccinated, boolean insurable){
        this.name = name;
        this.age = age;
        this.ownerName = ownerName;
        this.appointmentCost = appointmentCost;
        this.vaccinated = vaccinated;
        this.insurable = insurable;
    }

    public void profile(){
        System.out.println("Pet Profile");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Owner: " + ownerName);
        System.out.println("Appointment Cost:" + appointmentCost);
        System.out.println("Vaccinated: " + (vaccinated ? "yes" : "no"));
        System.out.println("Insurable: " + (insurable ? "yes" : "not"));
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }
    public void setAppointmentCost(double appointmentCost){
        this.appointmentCost = appointmentCost;
    }
    public void setVaccinated(boolean vaccinated){
        this.vaccinated = vaccinated;
    }
    public void setInsurable(boolean insurable){
        this.insurable = insurable;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public double getAppointmentCost(){
        return appointmentCost;
    }
    public boolean getVaccinated(){
        return vaccinated;
    }
    public boolean getInsurable(){
        return insurable;
    }


}