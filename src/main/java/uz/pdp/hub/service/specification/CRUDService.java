package uz.pdp.hub.service.specification;

import java.util.List;

/**
 * @param <RD> ResponseDto
 * @param <CD> CreateDto
 * @param <UD> UpdateDto
 * @param <K>  Primary Key field (id)
 */
public interface CRUDService<RD, CD, UD, K> {

    RD create(CD dto);

    RD update(K id, UD dto);

    RD get(K id);

    List<RD> getAll();

    void delete(K id);

}
