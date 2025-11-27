package model;
import java.sql.Date;
public class Booking {
    private int id;
    private String name;
    private String roomType;
    private Date checkIn;
    private Date checkOut;
    public Booking() {}
    public Booking(int id, String name, String roomType, Date checkIn, Date checkOut) {
        this.id = id;
        this.name = name;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public Date getCheckIn() { return checkIn; }
    public void setCheckIn(Date checkIn) { this.checkIn = checkIn; }
    public Date getCheckOut() { return checkOut; }
    public void setCheckOut(Date checkOut) { this.checkOut = checkOut; }
}