package com.vnu.trak_in.administration.usecase.addvoluntary;

import com.vnu.trak_in.exception.DuplicateEntityException;
import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.User;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.ManagerRepository;
import com.vnu.trak_in.user.repository.UserRepository;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import org.springframework.stereotype.Service;

@Service("add_voluntary")
public class Handler {
    private final UserRepository userRepository;
    private final ManagerRepository managerRepository;
    private final VoluntaryRepository voluntaryRepository;
    private final UserFactory userFactory;

    public Handler (UserRepository userRepository, ManagerRepository managerRepository, VoluntaryRepository voluntaryRepository, UserFactory userFactory) {
        this.userRepository = userRepository;
        this.managerRepository = managerRepository;
        this.voluntaryRepository = voluntaryRepository;
        this.userFactory = userFactory;
    }

    public void handle(Command command) {
        if (this.userRepository.findByUsername(command.userName()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with username %s already exists", command.userName()));
        }

        if (this.userRepository.findByIdentificationNumber(command.identificationNumber()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with identification number %d already exists", command.identificationNumber()));
        }

        Manager manager = this.managerRepository.findById(command.managerId()).orElseThrow(() -> new EntityNotFoundException("Manager not found."));

        Voluntary voluntary = this.userFactory.makeVoluntary(command.firstName(), command.lastName(), command.userName(), command.identificationNumber(),
                command.password(), command.regionalUnit(), command.eodDate(), command.dutyStation(), command.eodAtDutyStation(),
                command.hostAgency(), command.placeOfHomeLeave(), manager);

        this.voluntaryRepository.save(voluntary);
    }
}
