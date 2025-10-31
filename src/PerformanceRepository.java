import com.example.oa_system.model.Performance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Performance entity.
 */
@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Long> {
}