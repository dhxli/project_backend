package ru.isu.backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.isu.backend.entity.Ride;
import ru.isu.backend.repository.RideRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RideCleanupService {

    private static final Logger log = LoggerFactory.getLogger(RideCleanupService.class);

    private final RideRepository rideRepository;

    public RideCleanupService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    @Scheduled(fixedRate = 300000)
    @Transactional
    public void autoCompleteExpiredRides() {
        LocalDateTime now = LocalDateTime.now();

        List<Ride> expiredActive = rideRepository.findByDepartureTimeBeforeAndStatus(now, "ACTIVE");
        List<Ride> expiredFull = rideRepository.findByDepartureTimeBeforeAndStatus(now, "FULL");

        int completedCount = 0;

        for (Ride ride : expiredActive) {
            ride.setStatus("COMPLETED");
            completedCount++;
        }
        for (Ride ride : expiredFull) {
            ride.setStatus("COMPLETED");
            completedCount++;
        }

        if (completedCount > 0) {
            rideRepository.saveAll(expiredActive);
            rideRepository.saveAll(expiredFull);
            log.info("Completed {} expired rides", completedCount);
        }
    }
}