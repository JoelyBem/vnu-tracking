package com.vnu.trak_in.administration.usecase.addvoluntary;

import com.vnu.trak_in.exception.DuplicateEntityException;
import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.user.entity.User;
import com.vnu.trak_in.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service("add_voluntary")
public class Handler {
    private final UserRepository userRepository;

    public Handler (UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void handle(Command command) {
        if (this.userRepository.findByUsername(command.userName()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with username %s already exists", command.userName()));
        }

        if (this.userRepository.findByIdentificationNumber(command.identificationNumber()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with identification number %d already exists", command.identificationNumber()));
        }

        User manager = this.userRepository.findById(command.managerId()).orElseThrow(() -> new EntityNotFoundException("Manager not found."));

        User user = UserFactory.makeVoluntary(command.firstName(), command.lastName(), command.userName(), command.identificationNumber(),
                command.password(), command.regionalUnit(), command.eodDate(), command.dutyStation(), command.eodAtDutyStation(),
                command.hostAgency(), command.placeOfHomeLeave(), manager);

        this.userRepository.save(user);
    }
}
