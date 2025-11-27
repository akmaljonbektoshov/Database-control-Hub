package uz.pdp.hub.model.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.pdp.hub.model.entity.base.BaseEntity;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "project_database")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ProjectDatabase extends BaseEntity {

    private String name;
    private String description;


    @OneToOne
    @JoinColumn(name = "agent_id")
    private ProjectAgent agent;

    @OneToMany
    private List<ProjectDatabaseUser> members = new ArrayList<>();

}
