package ru.isu.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.isu.backend.entity.Ride;
import java.time.LocalDateTime;
import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByStatusAndRideType(String status, String rideType);
    List<Ride> findByStatus(String status);
    List<Ride> findByDriverId(Long driverId);
    List<Ride> findByDriverIdAndStatus(Long driverId, String status);
    List<Ride> findByDepartureTimeBeforeAndStatus(LocalDateTime time, String status);

    // Добавьте этот метод, если его нет
    boolean existsByIdAndDriverId(Long rideId, Long driverId);
}