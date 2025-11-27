package uz.pdp.hub.model.entity;

import jakarta.persistence.*;
import lombok.*;
import uz.pdp.hub.model.entity.base.BaseEntity;

@Entity
@Table(name = "auth_role")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class AuthRole extends BaseEntity {

    private String name;
    private String code;

//    @ManyToMany(fetch = FetchType.EAGER)
//    @JoinTable(
//            name = "auth_role_permission",
//            joinColumns = @JoinColumn(name = "role_id"),
//            inverseJoinColumns = @JoinColumn(name = "permission_id")
//    )
//    private List<AuthPermission> permissions;

}
