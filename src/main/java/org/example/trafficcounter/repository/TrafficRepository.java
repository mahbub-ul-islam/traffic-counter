package org.example.trafficcounter.repository;

import org.example.trafficcounter.model.Traffic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created by  : Mahbub
 * Date        : 11/10/2025
 * Project     : traffic-counter
 * File        : TrafficRepository
 */
@Repository
public interface TrafficRepository extends JpaRepository<Traffic, Long> {

    @Query("SELECT SUM(t.vehicleCount) FROM Traffic t WHERE t.isDeleted = false")
    Long getTotalCarsCount();

    @Query("SELECT CAST(t.timestamp AS date), SUM(t.vehicleCount) " +
            "FROM Traffic t " +
            "WHERE t.isDeleted = false " +
            "GROUP BY CAST(t.timestamp AS date) " +
            "ORDER BY CAST(t.timestamp AS date)")
    List<Object[]> getDailyCounts();

    @Query("SELECT t FROM Traffic t WHERE t.isDeleted = false ORDER BY t.vehicleCount DESC LIMIT 3")
    List<Traffic> findTop3ByOrderByVehicleCountDesc();

    @Query("SELECT t FROM Traffic t WHERE t.isDeleted = false ORDER BY t.timestamp ASC")
    List<Traffic> findAllByIsDeletedFalseOrderByTimestampAsc();
}
