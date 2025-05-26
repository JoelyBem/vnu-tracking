package com.vnu.trak_in.administration.usecase.addmanager;

import com.vnu.trak_in.exception.DuplicateEntityException;
import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.user.entity.User;
import com.vnu.trak_in.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service("add_manager")
public class Handler {
    private final UserRepository repository;
    private final UserFactory userFactory;

    public Handler(UserRepository repository, UserFactory userFactory) {
        this.repository = repository;
        this.userFactory = userFactory;
    }

    public void handle(Command command) {
        if (this.repository.findByUsername(command.userName()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with username %s already exists", command.userName()));
        }

        if (this.repository.findByIdentificationNumber(command.identificationNumber()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with identification number %d already exists", command.identificationNumber()));
        }

        User manager = this.userFactory.makeManager(command.firstName(), command.lastName(), command.userName(), command.sex(), command.identificationNumber(), command.password(), command.hostAgency());
        this.repository.save(manager);
    }
}
