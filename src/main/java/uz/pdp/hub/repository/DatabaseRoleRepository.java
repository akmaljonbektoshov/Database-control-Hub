package uz.pdp.hub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.hub.model.entity.DatabaseRole;

public interface DatabaseRoleRepository extends JpaRepository<DatabaseRole, String> {

}
