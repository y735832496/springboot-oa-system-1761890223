import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.oa_system.user.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}