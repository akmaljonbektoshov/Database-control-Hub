package uz.pdp.hub.service;

import org.springframework.stereotype.Service;
import uz.pdp.hub.mapper.specification.BaseMapper;
import uz.pdp.hub.repository.AuthUserRepository;
import uz.pdp.hub.service.specification.AbstractService;
import uz.pdp.hub.validator.specification.BaseValidator;

@Service
public class AuthUserService extends AbstractService<AuthUserRepository, BaseMapper, BaseValidator> {

    public AuthUserService(AuthUserRepository repository, BaseMapper mapper, BaseValidator validator) {
        super(repository, mapper, validator);
    }
}
