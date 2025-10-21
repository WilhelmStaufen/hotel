package mvc.hotel.models;

public class Quest {
    private int id;
    private String fullName;
    private String passportData;
    private String phone;

    public Quest(){}

    public Quest(int id, String fullName, String passportData, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.passportData = passportData;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPassportData() {
        return passportData;
    }

    public void setPassportData(String passportData) {
        this.passportData = passportData;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
