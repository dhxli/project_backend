package ru.isu.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.isu.backend.dto.request.CreateRideRequest;
import ru.isu.backend.dto.response.RideResponse;
import ru.isu.backend.dto.response.UserResponse;
import ru.isu.backend.entity.Booking;
import ru.isu.backend.entity.Ride;
import ru.isu.backend.entity.User;
import ru.isu.backend.exception.BadRequestException;
import ru.isu.backend.exception.ResourceNotFoundException;
import ru.isu.backend.repository.BookingRepository;
import ru.isu.backend.repository.RideRepository;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final BookingRepository bookingRepository;

    public List<RideResponse> getAllActive(String rideType) {
        List<Ride> rides;
        if (rideType != null && !rideType.isEmpty()) {
            rides = rideRepository.findByStatusAndRideType("ACTIVE", rideType);
        } else {
            rides = rideRepository.findByStatus("ACTIVE");
        }
        return rides.stream().map(this::mapToRideResponse).collect(Collectors.toList());
    }

    public RideResponse getById(Long id) {
        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Поездка не найдена"));
        return mapToRideResponse(ride);
    }

    public List<RideResponse> getRidesByDriver(Long driverId) {
        List<Ride> rides = rideRepository.findByDriverId(driverId);
        return rides.stream().map(this::mapToRideResponse).collect(Collectors.toList());
    }

    public List<RideResponse> getRidesByDriverAndStatus(Long driverId, String status) {
        List<Ride> rides = rideRepository.findByDriverIdAndStatus(driverId, status);
        return rides.stream().map(this::mapToRideResponse).collect(Collectors.toList());
    }

    public List<Booking> getBookingsByPassenger(Long passengerId) {
        return bookingRepository.findByPassengerId(passengerId);
    }

    @Transactional
    public RideResponse createRide(CreateRideRequest request, User driver) {
        Ride ride = new Ride();
        ride.setDriver(driver);
        ride.setOriginAddress(request.getOriginAddress());
        ride.setOriginLat(request.getOriginLat());
        ride.setOriginLng(request.getOriginLng());
        ride.setDestinationAddress(request.getDestinationAddress());
        ride.setDestinationLat(request.getDestinationLat());
        ride.setDestinationLng(request.getDestinationLng());
        ride.setDepartureTime(request.getDepartureTime());
        ride.setTotalSeats(request.getTotalSeats());
        ride.setAvailableSeats(request.getTotalSeats());
        ride.setPricePerSeat(request.getPricePerSeat());
        ride.setStatus("ACTIVE");
        ride.setDescription(request.getDescription());
        ride.setTrunkSpace(request.getTrunkSpace() != null ? request.getTrunkSpace() : "free");
        ride.setRideType(request.getRideType() != null ? request.getRideType() : "city");

        Ride savedRide = rideRepository.save(ride);
        return mapToRideResponse(savedRide);
    }

    @Transactional
    public Booking bookRide(Long rideId, Integer seats, User passenger) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new ResourceNotFoundException("Поездка не найдена"));

        if (!"ACTIVE".equals(ride.getStatus())) {
            throw new BadRequestException("Поездка уже недоступна для бронирования");
        }

        if (ride.getAvailableSeats() < seats) {
            throw new BadRequestException("Недостаточно свободных мест");
        }

        // Проверка, не забронировал ли уже пассажир эту поездку
        List<Booking> existingBookings = bookingRepository.findByPassengerId(passenger.getId());
        boolean alreadyBooked = existingBookings.stream()
                .anyMatch(b -> b.getRide().getId().equals(rideId));

        if (alreadyBooked) {
            throw new BadRequestException("Вы уже забронировали эту поездку");
        }

        Booking booking = new Booking();
        booking.setRide(ride);
        booking.setPassenger(passenger);
        booking.setSeatsBooked(seats);
        booking.setStatus("CONFIRMED");

        ride.setAvailableSeats(ride.getAvailableSeats() - seats);

        if (ride.getAvailableSeats() == 0) {
            ride.setStatus("FULL");
        }

        rideRepository.save(ride);
        return bookingRepository.save(booking);
    }

    @Transactional
    public RideResponse cancelRide(Long id, User driver) {
        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Поездка не найдена"));

        if (!ride.getDriver().getId().equals(driver.getId())) {
            throw new BadRequestException("Только водитель может отменить поездку");
        }

        if ("COMPLETED".equals(ride.getStatus())) {
            throw new BadRequestException("Нельзя отменить завершенную поездку");
        }

        ride.setStatus("CANCELLED");
        Ride savedRide = rideRepository.save(ride);
        return mapToRideResponse(savedRide);
    }

    private RideResponse mapToRideResponse(Ride ride) {
        UserResponse driverResponse = new UserResponse();
        driverResponse.setId(ride.getDriver().getId());
        driverResponse.setFullName(ride.getDriver().getFullName());
        driverResponse.setEmail(ride.getDriver().getEmail());
        driverResponse.setPhone(ride.getDriver().getPhone());
        driverResponse.setCarBrand(ride.getDriver().getCarBrand());
        driverResponse.setCarModel(ride.getDriver().getCarModel());
        driverResponse.setCarNumber(ride.getDriver().getCarNumber());
        driverResponse.setCarColor(ride.getDriver().getCarColor());
        driverResponse.setFuelConsumption(ride.getDriver().getFuelConsumption());

        RideResponse response = new RideResponse();
        response.setId(ride.getId());
        response.setDriver(driverResponse);
        response.setOriginAddress(ride.getOriginAddress());
        response.setOriginLat(ride.getOriginLat());
        response.setOriginLng(ride.getOriginLng());
        response.setDestinationAddress(ride.getDestinationAddress());
        response.setDestinationLat(ride.getDestinationLat());
        response.setDestinationLng(ride.getDestinationLng());
        response.setDepartureTime(ride.getDepartureTime());
        response.setTotalSeats(ride.getTotalSeats());
        response.setAvailableSeats(ride.getAvailableSeats());
        response.setPricePerSeat(ride.getPricePerSeat());
        response.setStatus(ride.getStatus());
        response.setDescription(ride.getDescription());
        response.setTrunkSpace(ride.getTrunkSpace());
        response.setRideType(ride.getRideType());

        return response;
    }
}