package reptileTankMonitor.controller;

import reptileTankMonitor.model.Species;
import reptileTankMonitor.model.Equipment;
import reptileTankMonitor.service.SpeciesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/species")
@CrossOrigin(origins = "*")
public class SpeciesController {
    
    @Autowired
    private SpeciesService speciesService;
    
    // CREATE - Create new species
    @PostMapping
    public ResponseEntity<Species> createSpecies(@RequestBody Species species) {
        try {
            Species createdSpecies = speciesService.createSpecies(species);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdSpecies);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get all species
    @GetMapping
    public ResponseEntity<List<Species>> getAllSpecies() {
        try {
            List<Species> species = speciesService.getAllSpecies();
            return ResponseEntity.ok(species);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get species by ID
    @GetMapping("/{id}")
    public ResponseEntity<Species> getSpeciesById(@PathVariable Long id) {
        try {
            Species species = speciesService.getSpeciesById(id);
            return ResponseEntity.ok(species);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get species by name
    @GetMapping("/name/{name}")
    public ResponseEntity<Species> getSpeciesByName(@PathVariable String name) {
        try {
            Species species = speciesService.getSpeciesByName(name);
            return ResponseEntity.ok(species);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get species by temperature
    @GetMapping("/temperature/{temperature}")
    public ResponseEntity<List<Species>> getSpeciesByTemperature(@PathVariable Double temperature) {
        try {
            List<Species> species = speciesService.getSpeciesByTemperature(temperature);
            return ResponseEntity.ok(species);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // READ - Get species by humidity
    @GetMapping("/humidity/{humidity}")
    public ResponseEntity<List<Species>> getSpeciesByHumidity(@PathVariable Double humidity) {
        try {
            List<Species> species = speciesService.getSpeciesByHumidity(humidity);
            return ResponseEntity.ok(species);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // UPDATE - Update species
    @PutMapping("/{id}")
    public ResponseEntity<Species> updateSpecies(@PathVariable Long id, @RequestBody Species speciesDetails) {
        try {
            Species updatedSpecies = speciesService.updateSpecies(id, speciesDetails);
            return ResponseEntity.ok(updatedSpecies);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // DELETE - Delete species
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecies(@PathVariable Long id) {
        try {
            speciesService.deleteSpecies(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // MANY-TO-MANY: Add equipment to species
    @PostMapping("/{speciesId}/equipment/{equipmentId}")
    public ResponseEntity<Species> addEquipmentToSpecies(@PathVariable Long speciesId, @PathVariable Long equipmentId) {
        try {
            Species species = speciesService.addEquipmentToSpecies(speciesId, equipmentId);
            return ResponseEntity.ok(species);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // MANY-TO-MANY: Remove equipment from species
    @DeleteMapping("/{speciesId}/equipment/{equipmentId}")
    public ResponseEntity<Species> removeEquipmentFromSpecies(@PathVariable Long speciesId, @PathVariable Long equipmentId) {
        try {
            Species species = speciesService.removeEquipmentFromSpecies(speciesId, equipmentId);
            return ResponseEntity.ok(species);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // MANY-TO-MANY: Get all equipment for species
    @GetMapping("/{speciesId}/equipment")
    public ResponseEntity<List<Equipment>> getEquipmentForSpecies(@PathVariable Long speciesId) {
        try {
            List<Equipment> equipment = speciesService.getEquipmentForSpecies(speciesId);
            return ResponseEntity.ok(equipment);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}