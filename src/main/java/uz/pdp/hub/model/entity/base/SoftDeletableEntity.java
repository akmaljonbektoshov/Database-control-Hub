package uz.pdp.hub.model.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.*;

@MappedSuperclass
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public abstract class SoftDeletableEntity extends IdentifiableEntity {

    @Column(name = "deleted")
    private boolean deleted = false;

}
