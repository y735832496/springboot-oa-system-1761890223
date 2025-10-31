import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PerformanceService {

    @Autowired
    private PerformanceRepository performanceRepository;

    /**
     * Create a new performance score entry for an employee.
     * 
     * @param performance The performance data to be saved.
     * @return The saved performance data.
     */
    @Transactional
    public Performance createPerformance(Performance performance) {
        return performanceRepository.save(performance);
    }

    /**
     * Retrieve all performance scores.
     * 
     * @return A list of all performance scores.
     */
    @Transactional(readOnly = true)
    public List<Performance> getAllPerformances() {
        return performanceRepository.findAll();
    }

    /**
     * Find a performance score by its ID.
     * 
     * @param id The ID of the performance score to find.
     * @return An Optional containing the performance score if found, or empty if not.
     */
    @Transactional(readOnly = true)
    public Optional<Performance> getPerformanceById(Long id) {
        return performanceRepository.findById(id);
    }

    /**
     * Update an existing performance score for an employee.
     * 
     * @param id The ID of the performance score to update.
     * @param performance The new performance data.
     * @return The updated performance data.
     */
    @Transactional
    public Performance updatePerformance(Long id, Performance performance) {
        return performanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Performance not found with id: " + id));
    }

    /**
     * Delete a performance score by its ID.
     * 
     * @param id The ID of the performance score to delete.
     */
    @Transactional
    public void deletePerformance(Long id) {
        Performance performance = performanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Performance not found with id: " + id));
        performanceRepository.delete(performance);
    }
}