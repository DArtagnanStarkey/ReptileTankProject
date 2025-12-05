package reptileTankMonitor.controller;

import reptileTankMonitor.model.TankMaintenance;
import reptileTankMonitor.dto.TankMaintenanceDTO;
import reptileTankMonitor.service.TankMaintenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
@CrossOrigin(origins = "*")
public class TankMaintenanceController {
    
    @Autowired
    private TankMaintenanceService tankMaintenanceService;
    
    // CREATE - Create new maintenance record
    @PostMapping
    public ResponseEntity<TankMaintenanceDTO> createMaintenance(
            @RequestParam Long tankId,
            @RequestParam Long equipmentId,
            @RequestBody TankMaintenance maintenance) {
        try {
            TankMaintenanceDTO createdMaintenance = tankMaintenanceService.createMaintenance(maintenance, tankId, equipmentId);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdMaintenance);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get all maintenance records
    @GetMapping
    public ResponseEntity<List<TankMaintenanceDTO>> getAllMaintenance() {
        try {
            List<TankMaintenanceDTO> maintenance = tankMaintenanceService.getAllMaintenance();
            return ResponseEntity.ok(maintenance);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get maintenance by ID
    @GetMapping("/{id}")
    public ResponseEntity<TankMaintenanceDTO> getMaintenanceById(@PathVariable Long id) {
        try {
            TankMaintenanceDTO maintenance = tankMaintenanceService.getMaintenanceById(id);
            return ResponseEntity.ok(maintenance);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get maintenance by tank ID
    @GetMapping("/tank/{tankId}")
    public ResponseEntity<List<TankMaintenanceDTO>> getMaintenanceByTankId(@PathVariable Long tankId) {
        try {
            List<TankMaintenanceDTO> maintenance = tankMaintenanceService.getMaintenanceByTankId(tankId);
            return ResponseEntity.ok(maintenance);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get maintenance by equipment ID
    @GetMapping("/equipment/{equipmentId}")
    public ResponseEntity<List<TankMaintenanceDTO>> getMaintenanceByEquipmentId(@PathVariable Long equipmentId) {
        try {
            List<TankMaintenanceDTO> maintenance = tankMaintenanceService.getMaintenanceByEquipmentId(equipmentId);
            return ResponseEntity.ok(maintenance);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // UPDATE - Update maintenance record
    @PutMapping("/{id}")
    public ResponseEntity<TankMaintenanceDTO> updateMaintenance(@PathVariable Long id, @RequestBody TankMaintenance maintenanceDetails) {
        try {
            TankMaintenanceDTO updatedMaintenance = tankMaintenanceService.updateMaintenance(id, maintenanceDetails);
            return ResponseEntity.ok(updatedMaintenance);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // DELETE - Delete maintenance record
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenance(@PathVariable Long id) {
        try {
            tankMaintenanceService.deleteMaintenance(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}