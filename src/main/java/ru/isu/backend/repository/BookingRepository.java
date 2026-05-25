package ru.isu.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.isu.backend.entity.Booking;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByPassengerId(Long passengerId);
    List<Booking> findByRideId(Long rideId);
}