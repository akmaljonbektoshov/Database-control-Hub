package uz.pdp.hub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.hub.model.entity.AuthUser;

public interface AuthUserRepository extends JpaRepository<AuthUser, String> {

}
