public class Passenger {
    private int id;
    private String name;
    private int age;
    private String gender;
    private int seatNumber;

    public Passenger(String name, int age, String gender, int seatNumber) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.seatNumber = seatNumber;
    }

    public Passenger(int id, String name, int age, String gender, int seatNumber) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.seatNumber = seatNumber;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public int getSeatNumber() { return seatNumber; }
}
