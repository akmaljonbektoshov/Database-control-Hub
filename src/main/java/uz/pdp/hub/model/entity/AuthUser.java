package uz.pdp.hub.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;
import uz.pdp.hub.model.entity.base.BaseEntity;

@Entity
@Table(name = "auth_user")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class AuthUser extends BaseEntity {

    private String name;
    private String username;
    private String password;

    private String email;
    private String phone;

    @ManyToOne
    private AuthRole role;

}
