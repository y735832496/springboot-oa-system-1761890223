import com.example.oa.system.model.Employee;
import com.example.oa.system.model.Performance;
import com.example.oa.system.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {

    @Autowired
    private PerformanceService performanceService;

    /**
     * Create a new performance record for an employee.
     *
     * @param performance The performance details to be saved.
     * @return ResponseEntity with status and performance details.
     */
    @PostMapping("/create")
    public ResponseEntity<Performance> createPerformance(@RequestBody Performance performance) {
        try {
            Performance savedPerformance = performanceService.savePerformance(performance);
            return ResponseEntity.ok(savedPerformance);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    /**
     * Retrieve all performance records.
     *
     * @return ResponseEntity with status and list of performances.
     */
    @GetMapping("/all")
    public ResponseEntity<List<Performance>> getAllPerformances() {
        try {
            List<Performance> performances = performanceService.getAllPerformances();
            return ResponseEntity.ok(performances);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    /**
     * Update an existing performance record.
     *
     * @param id           The ID of the performance to update.
     * @param performance  The updated performance details.
     * @return ResponseEntity with status and updated performance details.
     */
    @PutMapping("/update/{id}")
    public ResponseEntity<Performance> updatePerformance(@PathVariable Long id, @RequestBody Performance performance) {
        try {
            Performance updatedPerformance = performanceService.updatePerformance(id, performance);
            return ResponseEntity.ok(updatedPerformance);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    /**
     * Delete a performance record by ID.
     *
     * @param id The ID of the performance to delete.
     * @return ResponseEntity with status.
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletePerformance(@PathVariable Long id) {
        try {
            performanceService.deletePerformance(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}