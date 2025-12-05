package reptileTankMonitor.repository;

import reptileTankMonitor.model.TankMaintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TankMaintenanceRepository extends JpaRepository<TankMaintenance, Long> {
    
    @Query("SELECT tm FROM TankMaintenance tm WHERE tm.tank.id = :tankId")
    List<TankMaintenance> findByTankId(@Param("tankId") Long tankId);
    
    @Query("SELECT tm FROM TankMaintenance tm WHERE tm.equipment.id = :equipmentId")
    List<TankMaintenance> findByEquipmentId(@Param("equipmentId") Long equipmentId);
    
    @Query("SELECT tm FROM TankMaintenance tm ORDER BY tm.maintenanceDate DESC")
    List<TankMaintenance> findAllOrderByDateDesc();
}