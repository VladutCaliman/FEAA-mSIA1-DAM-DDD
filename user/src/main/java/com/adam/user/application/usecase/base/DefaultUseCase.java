package com.adam.user.application.usecase.base;

import com.adam.user.application.mapper.ApplicationMapper;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

public abstract class DefaultUsecase<_RETURN, _COMMAND> {
    @Autowired protected ApplicationMapper mapper;
    @Autowired protected UserRepository repository;
    @Autowired protected PasswordEncoder encoder;

    public abstract _RETURN execute(_COMMAND information);
}
