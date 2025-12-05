package reptileTankMonitor.dto;

import java.time.LocalDateTime;

public class TankMaintenanceDTO {
    private Long id;
    private LocalDateTime maintenanceDate;
    private String maintenanceType;
    private String notes;
    private Long tankId;
    private String tankName;
    private Long equipmentId;
    private String equipmentName;

    // Default constructor
    public TankMaintenanceDTO() {}

    // Constructor from TankMaintenance entity
    public TankMaintenanceDTO(reptileTankMonitor.model.TankMaintenance maintenance) {
        this.id = maintenance.getId();
        this.maintenanceDate = maintenance.getMaintenanceDate();
        this.maintenanceType = maintenance.getMaintenanceType();
        this.notes = maintenance.getNotes();
        this.tankId = maintenance.getTank() != null ? maintenance.getTank().getId() : null;
        this.tankName = maintenance.getTank() != null ? maintenance.getTank().getName() : null;
        this.equipmentId = maintenance.getEquipment() != null ? maintenance.getEquipment().getId() : null;
        this.equipmentName = maintenance.getEquipment() != null ? maintenance.getEquipment().getName() : null;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getMaintenanceDate() { return maintenanceDate; }
    public void setMaintenanceDate(LocalDateTime maintenanceDate) { this.maintenanceDate = maintenanceDate; }

    public String getMaintenanceType() { return maintenanceType; }
    public void setMaintenanceType(String maintenanceType) { this.maintenanceType = maintenanceType; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Long getTankId() { return tankId; }
    public void setTankId(Long tankId) { this.tankId = tankId; }

    public String getTankName() { return tankName; }
    public void setTankName(String tankName) { this.tankName = tankName; }

    public Long getEquipmentId() { return equipmentId; }
    public void setEquipmentId(Long equipmentId) { this.equipmentId = equipmentId; }

    public String getEquipmentName() { return equipmentName; }
    public void setEquipmentName(String equipmentName) { this.equipmentName = equipmentName; }
}