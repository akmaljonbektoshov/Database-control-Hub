package uz.pdp.hub.model.entity.base;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.*;

@MappedSuperclass
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public abstract class IdentifiableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

}
