package ru.isu.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import ru.isu.backend.dto.request.CreateRideRequest;
import ru.isu.backend.dto.response.RideResponse;
import ru.isu.backend.entity.Booking;
import ru.isu.backend.entity.User;
import ru.isu.backend.service.AuthService;
import ru.isu.backend.service.RideService;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;
    private final AuthService authService;

    @GetMapping
    public ResponseEntity<List<RideResponse>> getAll(@RequestParam(required = false) String rideType) {
        return ResponseEntity.ok(rideService.getAllActive(rideType));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RideResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.getById(id));
    }

    @GetMapping("/driver/my")
    public ResponseEntity<List<RideResponse>> getMyDriverRides(
            @RequestParam(required = false) String status,
            @AuthenticationPrincipal UserDetails userDetails) {
        User driver = authService.getCurrentUser(userDetails.getUsername());
        List<RideResponse> rides;
        if (status != null && !status.isEmpty()) {
            rides = rideService.getRidesByDriverAndStatus(driver.getId(), status);
        } else {
            rides = rideService.getRidesByDriver(driver.getId());
        }
        return ResponseEntity.ok(rides);
    }

    @GetMapping("/bookings/my")
    public ResponseEntity<List<Booking>> getMyBookings(@AuthenticationPrincipal UserDetails userDetails) {
        User passenger = authService.getCurrentUser(userDetails.getUsername());
        return ResponseEntity.ok(rideService.getBookingsByPassenger(passenger.getId()));
    }

    @PostMapping
    public ResponseEntity<RideResponse> create(@Valid @RequestBody CreateRideRequest request,
                                               @AuthenticationPrincipal UserDetails userDetails) {
        User driver = authService.getCurrentUser(userDetails.getUsername());
        return ResponseEntity.ok(rideService.createRide(request, driver));
    }

    @PostMapping("/{id}/book")
    public ResponseEntity<Booking> book(@PathVariable Long id,
                                        @RequestParam Integer seats,
                                        @AuthenticationPrincipal UserDetails userDetails) {
        User passenger = authService.getCurrentUser(userDetails.getUsername());
        return ResponseEntity.ok(rideService.bookRide(id, seats, passenger));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<RideResponse> cancel(@PathVariable Long id,
                                               @AuthenticationPrincipal UserDetails userDetails) {
        User driver = authService.getCurrentUser(userDetails.getUsername());
        return ResponseEntity.ok(rideService.cancelRide(id, driver));
    }
}