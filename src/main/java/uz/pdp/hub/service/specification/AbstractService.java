package uz.pdp.hub.service.specification;

import lombok.RequiredArgsConstructor;
import uz.pdp.hub.mapper.specification.BaseMapper;
import uz.pdp.hub.validator.specification.BaseValidator;

@RequiredArgsConstructor
public abstract class AbstractService<R, M extends BaseMapper, V extends BaseValidator> {

    protected final R repository;
    protected final M mapper;
    protected final V validator;

}
