package reptileTankMonitor.repository;

import reptileTankMonitor.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpeciesRepository extends JpaRepository<Species, Long> {
    
    Optional<Species> findByName(String name);
    
    @Query("SELECT s FROM Species s WHERE s.minTemp <= :temp AND s.maxTemp >= :temp")
    List<Species> findByTemperatureRange(@Param("temp") Double temp);
    
    @Query("SELECT s FROM Species s WHERE s.minHumidity <= :humidity AND s.maxHumidity >= :humidity")
    List<Species> findByHumidityRange(@Param("humidity") Double humidity);
}