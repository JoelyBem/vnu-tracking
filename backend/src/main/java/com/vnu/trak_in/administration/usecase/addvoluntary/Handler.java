package com.vnu.trak_in.administration.usecase.addvoluntary;

import com.vnu.trak_in.EventPublisher;
import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.agency.repository.AgencyRepository;
import com.vnu.trak_in.exception.DuplicateEntityException;
import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.ManagerRepository;
import com.vnu.trak_in.user.repository.UserRepository;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("add_voluntary")
public class Handler {
    private final UserRepository userRepository;
    private final ManagerRepository managerRepository;
    private final VoluntaryRepository voluntaryRepository;
    private AgencyRepository agencyRepository;
    private final UserFactory userFactory;
    private final EventPublisher eventPublisher;

    public Handler (
            UserRepository userRepository,
            ManagerRepository managerRepository,
            VoluntaryRepository voluntaryRepository,
            AgencyRepository agencyRepository,
            UserFactory userFactory,
            EventPublisher eventPublisher
    ) {
        this.userRepository = userRepository;
        this.managerRepository = managerRepository;
        this.voluntaryRepository = voluntaryRepository;
        this.agencyRepository = agencyRepository;
        this.userFactory = userFactory;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public void handle(Command command) {
        if (this.userRepository.findByUsername(command.userName()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with username %s already exists", command.userName()));
        }

        if (this.userRepository.findByIdentificationNumber(command.identificationNumber()).isPresent()) {
            throw new DuplicateEntityException(String.format("User with identification number %d already exists", command.identificationNumber()));
        }

        Manager manager = this.managerRepository.findById(command.managerId()).orElseThrow(() -> new EntityNotFoundException("Manager not found."));
        Agency agency = this.agencyRepository.findById(command.hostAgencyId()).orElseThrow(() -> new EntityNotFoundException("Agency not found."));

        Voluntary voluntary = this.userFactory.makeVoluntary(command.firstName(), command.lastName(), command.userName(), command.sex(), command.identificationNumber(),
                command.password(), command.regionalUnit(), command.eodDate(), command.contractDuration(), command.dutyStation(), command.eodAtDutyStation(),
                agency, command.placeOfHomeLeave(), manager);

        this.voluntaryRepository.save(voluntary);
        System.out.println("Initializing remaining leaves.");
        this.eventPublisher.publishEvent(voluntary.releaseEvents());
    }
}
