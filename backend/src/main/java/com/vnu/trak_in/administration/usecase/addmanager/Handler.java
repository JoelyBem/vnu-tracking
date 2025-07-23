package com.vnu.trak_in.administration.usecase.addmanager;

import org.springframework.stereotype.Service;

import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.agency.repository.AgencyRepository;
import com.vnu.trak_in.exception.DuplicateEntityException;
import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.user.entity.User;
import com.vnu.trak_in.user.repository.UserRepository;

@Service("add_manager")
public class Handler {
    private final UserRepository repository;
    private final UserFactory userFactory;
    private final AgencyRepository agencyRepository;

public Handler(UserRepository repository, UserFactory userFactory, AgencyRepository agencyRepository) {
    this.repository = repository;
    this.userFactory = userFactory;
    this.agencyRepository = agencyRepository;
}

    public void handle(Command command) {
        if (this.repository.findByUsername(command.userName()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with username %s already exists", command.userName()));
        }

        if (this.repository.findByIdentificationNumber(command.identificationNumber()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with identification number %d already exists", command.identificationNumber()));
        }

        Agency agency = agencyRepository.findById(command.hostAgencyId())
                        .orElseThrow(() -> new EntityNotFoundException("Agency not found."));

        User manager = this.userFactory.makeManager(command.firstName(), command.lastName(), command.userName(), command.sex(), command.identificationNumber(), command.password(), agency );
        this.repository.save(manager);
    }
}
