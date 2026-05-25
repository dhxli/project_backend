package ru.isu.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CreateRideRequest {

    @NotBlank(message = "Адрес отправления обязателен")
    private String originAddress;

    @NotNull(message = "Широта отправления обязательна")
    private Double originLat;

    @NotNull(message = "Долгота отправления обязательна")
    private Double originLng;

    @NotBlank(message = "Адрес назначения обязателен")
    private String destinationAddress;

    @NotNull(message = "Широта назначения обязательна")
    private Double destinationLat;

    @NotNull(message = "Долгота назначения обязательна")
    private Double destinationLng;

    @NotNull(message = "Время отправления обязательно")
    @Future(message = "Время отправления должно быть в будущем")
    private LocalDateTime departureTime;

    @Min(value = 1, message = "Минимум 1 место")
    @Max(value = 8, message = "Максимум 8 мест")
    private Integer totalSeats;

    @Min(value = 0, message = "Цена не может быть отрицательной")
    @Max(value = 100000, message = "Цена не может превышать 100000")
    private BigDecimal pricePerSeat;

    private String description;

    @Pattern(regexp = "free|occupied", message = "trunkSpace должен быть 'free' или 'occupied'")
    private String trunkSpace = "free";

    @Pattern(regexp = "city|intercity", message = "rideType должен быть 'city' или 'intercity'")
    private String rideType = "city";
}