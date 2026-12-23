package com.dbrizuela.lakecheck;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

//the repo that will actually query to the DB
@Repository
public interface WaterLevelReadingRepository extends JpaRepository<WaterLevelReading, Long> {

    //must add modifying since we are mod the db and transactional
    @Modifying
    @Transactional
    //add a custom SQL for insert a query for duplicates so when conflict it just drops that row
    @Query(
            value = "INSERT INTO water_level_reading (measured_at, lake_id, value) " +
                    "VALUES(:measuredAt, :lakeId, :value) ON CONFLICT (lake_id, measured_at) DO NOTHING",
            nativeQuery = true)
    int insertIfNew(@Param("measuredAt") Instant measuredAt, @Param("lakeId") Long lakeId, @Param("value")BigDecimal value);

    //instead of writing SQL springboot derives the method (returns the latest reading of a lake measurement) <Optional> in case no readings
    //returns Optional
    Optional<WaterLevelReading> findFirstByLakeOrderByMeasuredAtDesc(Lake lake);

    //another derrived query for a lake after a time sorted by measured at
    List<WaterLevelReading> findAllByLakeAndMeasuredAtAfterOrderByMeasuredAtAsc(Lake lake, Instant since);
}
