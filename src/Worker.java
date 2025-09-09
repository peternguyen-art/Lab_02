public class Worker extends Person {
    private double hourlyRate;

    public Worker(String IDNum, String firstName, String lastName, String title, int age, double hourlyRate) {
        super(IDNum, firstName, lastName, title, age);
        this.hourlyRate = hourlyRate;
    }

    //or

    public Worker(Person p, double hourlyRate) {
        super(p.getID(), p.getFirstName(), p.getLastName(), p.getTitle(), p.getAge());
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {return hourlyRate;}

    public void setHourlyRate(double hourlyRate) {this.hourlyRate = hourlyRate;}

    @Override
    public String toString() {
        return super.toString() + "Worker{" + "Hourly Rate: " + hourlyRate + "}";
    }

}