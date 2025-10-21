package mvc.hotel.models;

public class Hotel {
    private int id;
    private String name;
    private String inn;
    private String address;
    private String director;

    public Hotel() {}


    public Hotel(int id, String name, String inn, String address, String director) {
        this.id = id;
        this.name = name;
        this.inn = inn;
        this.address = address;
        this.director = director;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getInn() { return inn; }
    public void setInn(String inn) { this.inn = inn; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
}