package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface TransportRepository extends JpaRepository<Transport, Integer> {

    @Query("FROM Transport t")
    List<Transport> getAllTransports();
}