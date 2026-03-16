package com.inventra.inventra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventra.inventra.model.Battery;
import java.util.Optional;

public interface BatteryRepository extends JpaRepository<Battery,Long>{

    Optional<Battery> findBySku(String sku);

}