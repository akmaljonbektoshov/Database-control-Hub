package uz.pdp.hub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.hub.model.entity.AuthRole;

public interface AuthRoleRepository extends JpaRepository<AuthRole, String> {

}
