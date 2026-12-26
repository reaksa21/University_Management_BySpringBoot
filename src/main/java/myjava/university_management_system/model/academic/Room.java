package myjava.university_management_system.model.academic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import myjava.university_management_system.enums.RoomType;
import org.hibernate.annotations.Nationalized;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private Long roomId;

    @Column(name = "room_code", nullable = false, unique = true, length = 30)
    private String roomCode;

    @Nationalized
    @Column(name = "building_name", length = 100)
    private String buildingName;

    @Nationalized
    @Column(name = "floor_no", length = 20)
    private String floorNo;

    @Column(name = "capacity", nullable = false)
    private Integer capacity = 40;

    @Enumerated(EnumType.STRING)
    @Column(name = "room_type", nullable = false, length = 20)
    private RoomType roomType = RoomType.LECTURE;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    public Room() {
    }

    public Room(String roomCode, String buildingName, String floorNo, Integer capacity, RoomType roomType) {
        this.roomCode = roomCode;
        this.buildingName = buildingName;
        this.floorNo = floorNo;
        this.capacity = capacity;
        this.roomType = roomType;
        this.active = true;
    }

    public Long getRoomId() {
        return roomId;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(String floorNo) {
        this.floorNo = floorNo;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}