package uz.pdp.hub.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import uz.pdp.hub.model.entity.base.BaseEntity;

@Entity
@Table(name = "database_role")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class DatabaseRole extends BaseEntity {

    private String name;
    private String code;
    private String description;

}
