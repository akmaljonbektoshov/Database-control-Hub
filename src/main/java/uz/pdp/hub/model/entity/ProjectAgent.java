package uz.pdp.hub.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import uz.pdp.hub.model.entity.base.BaseEntity;

@Entity
@Table(name = "project_agent")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ProjectAgent extends BaseEntity {

    private String name;
    private String databaseUsername;
    private String databasePassword;
    private String databaseUrl;
//    private String callbackUrl;  // http://kun.uz/agent/postpdated

}
