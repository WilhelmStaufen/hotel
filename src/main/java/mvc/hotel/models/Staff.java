package mvc.hotel.models;

public class Staff {
    private int id;
    private int hotelId;      // связь с отелем
    private int positionId;   // связь с должностью
    private String inn;       // ИНН сотрудника
    private String fullName;  // ФИО сотрудника


    public Staff() {}

    public Staff(int id, int hotelId, int positionId, String inn, String fullName) {
        this.id = id;
        this.hotelId = hotelId;
        this.positionId = positionId;
        this.inn = inn;
        this.fullName = fullName;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHotelId() { return hotelId; }
    public void setHotelId(int hotelId) { this.hotelId = hotelId; }

    public int getPositionId() { return positionId; }
    public void setPositionId(int positionId) { this.positionId = positionId; }

    public String getInn() { return inn; }
    public void setInn(String inn) { this.inn = inn; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}