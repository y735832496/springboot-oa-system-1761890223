import com.example.oa.system.model.Performance;
import com.example.oa.system.repository.PerformanceRepository;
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
     * Create a new performance record.
     *
     * @param performance the performance to create
     * @return the created performance
     */
    @Transactional
    public Performance createPerformance(Performance performance) {
        return performanceRepository.save(performance);
    }

    /**
     * Update an existing performance record.
     *
     * @param performance the performance to update
     * @return the updated performance
     */
    @Transactional
    public Performance updatePerformance(Performance performance) {
        return performanceRepository.save(performance);
    }

    /**
     * Get a performance by its id.
     *
     * @param id the id of the performance
     * @return the performance with the given id
     */
    @Transactional(readOnly = true)
    public Optional<Performance> getPerformanceById(Long id) {
        return performanceRepository.findById(id);
    }

    /**
     * Get all performance records.
     *
     * @return a list of all performances
     */
    @Transactional(readOnly = true)
    public List<Performance> getAllPerformances() {
        return performanceRepository.findAll();
    }

    /**
     * Delete a performance by its id.
     *
     * @param id the id of the performance to delete
     */
    @Transactional
    public void deletePerformance(Long id) {
        performanceRepository.deleteById(id);
    }
}