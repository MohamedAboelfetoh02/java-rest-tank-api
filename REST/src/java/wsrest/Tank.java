package wsrest;

public class Tank {
    public String name;
    public String country;
    public double gunCaliber;
    public int frontArmor;
    public int speed;
    public int crew;

    public Tank() {} // Required by JAX-RS

    public Tank(String name, String country, double gunCaliber, int frontArmor, int speed, int crew) {
        this.name = name;
        this.country = country;
        this.gunCaliber = gunCaliber;
        this.frontArmor = frontArmor;
        this.speed = speed;
        this.crew = crew;
    }
}
