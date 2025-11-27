package uz.pdp.hub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.hub.model.entity.ProjectDatabaseUser;

public interface ProjectDatabaseUserRepository extends JpaRepository<ProjectDatabaseUser, String> {

}
