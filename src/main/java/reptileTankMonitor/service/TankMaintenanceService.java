package reptileTankMonitor.service;

import reptileTankMonitor.model.TankMaintenance;
import reptileTankMonitor.model.Tank;
import reptileTankMonitor.model.Equipment;
import reptileTankMonitor.dto.TankMaintenanceDTO;
import reptileTankMonitor.repository.TankMaintenanceRepository;
import reptileTankMonitor.repository.TankRepository;
import reptileTankMonitor.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TankMaintenanceService {
    
    @Autowired
    private TankMaintenanceRepository tankMaintenanceRepository;
    
    @Autowired
    private TankRepository tankRepository;
    
    @Autowired
    private EquipmentRepository equipmentRepository;
    
    // CREATE
    public TankMaintenanceDTO createMaintenance(TankMaintenance maintenance, Long tankId, Long equipmentId) {
        Tank tank = tankRepository.findById(tankId)
            .orElseThrow(() -> new RuntimeException("Tank not found with id: " + tankId));
        Equipment equipment = equipmentRepository.findById(equipmentId)
            .orElseThrow(() -> new RuntimeException("Equipment not found with id: " + equipmentId));
        
        maintenance.setTank(tank);
        maintenance.setEquipment(equipment);
        TankMaintenance savedMaintenance = tankMaintenanceRepository.save(maintenance);
        return new TankMaintenanceDTO(savedMaintenance);
    }
    
    // READ - All maintenance records
    public List<TankMaintenanceDTO> getAllMaintenance() {
        return tankMaintenanceRepository.findAllOrderByDateDesc().stream()
            .map(TankMaintenanceDTO::new)
            .collect(Collectors.toList());
    }
    
    // READ - By ID
    public TankMaintenanceDTO getMaintenanceById(Long id) {
        TankMaintenance maintenance = tankMaintenanceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Maintenance record not found with id: " + id));
        return new TankMaintenanceDTO(maintenance);
    }
    
    // READ - By Tank ID
    public List<TankMaintenanceDTO> getMaintenanceByTankId(Long tankId) {
        return tankMaintenanceRepository.findByTankId(tankId).stream()
            .map(TankMaintenanceDTO::new)
            .collect(Collectors.toList());
    }
    
    // READ - By Equipment ID
    public List<TankMaintenanceDTO> getMaintenanceByEquipmentId(Long equipmentId) {
        return tankMaintenanceRepository.findByEquipmentId(equipmentId).stream()
            .map(TankMaintenanceDTO::new)
            .collect(Collectors.toList());
    }
    
    // UPDATE
    public TankMaintenanceDTO updateMaintenance(Long id, TankMaintenance maintenanceDetails) {
        TankMaintenance maintenance = tankMaintenanceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Maintenance record not found with id: " + id));
        
        maintenance.setMaintenanceDate(maintenanceDetails.getMaintenanceDate());
        maintenance.setMaintenanceType(maintenanceDetails.getMaintenanceType());
        maintenance.setNotes(maintenanceDetails.getNotes());
        
        TankMaintenance updatedMaintenance = tankMaintenanceRepository.save(maintenance);
        return new TankMaintenanceDTO(updatedMaintenance);
    }
    
    // DELETE
    public void deleteMaintenance(Long id) {
        TankMaintenance maintenance = tankMaintenanceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Maintenance record not found with id: " + id));
        tankMaintenanceRepository.delete(maintenance);
    }
}