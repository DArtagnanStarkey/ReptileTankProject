package reptileTankMonitor.service;

import reptileTankMonitor.model.Species;
import reptileTankMonitor.model.Equipment;
import reptileTankMonitor.repository.SpeciesRepository;
import reptileTankMonitor.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SpeciesService {
    
    @Autowired
    private SpeciesRepository speciesRepository;
    
    @Autowired
    private EquipmentRepository equipmentRepository;
    
    // CREATE
    public Species createSpecies(Species species) {
        // Check if species with same name already exists
        Optional<Species> existingSpecies = speciesRepository.findByName(species.getName());
        if (existingSpecies.isPresent()) {
            throw new RuntimeException("Species with name '" + species.getName() + "' already exists");
        }
        return speciesRepository.save(species);
    }
    
    // READ - All species
    public List<Species> getAllSpecies() {
        return speciesRepository.findAll();
    }
    
    // READ - By ID
    public Species getSpeciesById(Long id) {
        return speciesRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Species not found with id: " + id));
    }
    
    // READ - By name
    public Species getSpeciesByName(String name) {
        return speciesRepository.findByName(name)
            .orElseThrow(() -> new RuntimeException("Species not found with name: " + name));
    }
    
    // READ - By temperature range
    public List<Species> getSpeciesByTemperature(Double temperature) {
        return speciesRepository.findByTemperatureRange(temperature);
    }
    
    // READ - By humidity range
    public List<Species> getSpeciesByHumidity(Double humidity) {
        return speciesRepository.findByHumidityRange(humidity);
    }
    
    // UPDATE
    public Species updateSpecies(Long id, Species speciesDetails) {
        Species species = getSpeciesById(id);
        
        species.setName(speciesDetails.getName());
        species.setMinTemp(speciesDetails.getMinTemp());
        species.setMaxTemp(speciesDetails.getMaxTemp());
        species.setMinHumidity(speciesDetails.getMinHumidity());
        species.setMaxHumidity(speciesDetails.getMaxHumidity());
        
        return speciesRepository.save(species);
    }
    
    // DELETE
    public void deleteSpecies(Long id) {
        Species species = getSpeciesById(id);
        
        // Check if species has associated tanks
        if (!species.getTanks().isEmpty()) {
            throw new RuntimeException("Cannot delete species with associated tanks. Please reassign or delete tanks first.");
        }
        
        speciesRepository.delete(species);
    }
    
    // MANY-TO-MANY: Add equipment to species
    public Species addEquipmentToSpecies(Long speciesId, Long equipmentId) {
        Species species = getSpeciesById(speciesId);
        Equipment equipment = equipmentRepository.findById(equipmentId)
            .orElseThrow(() -> new RuntimeException("Equipment not found with id: " + equipmentId));
        
        species.addEquipment(equipment);
        return speciesRepository.save(species);
    }
    
    // MANY-TO-MANY: Remove equipment from species
    public Species removeEquipmentFromSpecies(Long speciesId, Long equipmentId) {
        Species species = getSpeciesById(speciesId);
        Equipment equipment = equipmentRepository.findById(equipmentId)
            .orElseThrow(() -> new RuntimeException("Equipment not found with id: " + equipmentId));
        
        species.removeEquipment(equipment);
        return speciesRepository.save(species);
    }
    
    // MANY-TO-MANY: Get all equipment for species
    public List<Equipment> getEquipmentForSpecies(Long speciesId) {
        Species species = getSpeciesById(speciesId);
        return species.getRecommendedEquipment();
    }
}