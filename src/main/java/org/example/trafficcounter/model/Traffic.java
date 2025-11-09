package org.example.trafficcounter.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : Traffic
 */

@Table(
        name = "traffic",
        schema = "traffic_monitor",
        indexes = {
                @Index(name = "idx_traffic_timestamp", columnList = "timestamp")
        }
)
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Traffic extends BaseEntity {

    @NotNull(message = "Timestamp cannot be null")
    @Column(name = "timestamp", nullable = false, unique = true)
    private LocalDateTime timestamp;

    @NotNull(message = "Cars count cannot be null")
    @PositiveOrZero(message = "Cars count must be zero or positive")
    @Column(name = "vehicle_count", nullable = false)
    private Long vehicleCount;
}
