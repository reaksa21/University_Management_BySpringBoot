package myjava.university_management_system.repository;

import myjava.university_management_system.model.academic.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findAllByOrderByRoomCodeAsc();

    List<Room> findByActiveTrueOrderByRoomCodeAsc();

    boolean existsByRoomCodeIgnoreCase(String roomCode);
}