package com.vnu.trak_in.agency.usecase.AddAgency;

import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.agency.repository.AgencyRepository;
import com.vnu.trak_in.exception.DuplicateEntityException;
import org.springframework.stereotype.Component;

@Component(value = "add_agency")
public class Handler {
    private final AgencyRepository agencyRepository;

    public Handler(AgencyRepository agencyRepository) {
        this.agencyRepository = agencyRepository;
    }

    public void handle(Command command) {
        if (this.agencyRepository.findByName(command.getName()).isPresent()) {
            throw new DuplicateEntityException(String.format("Agency with name %s already exists.", command.getName()));
        }

        Agency agency = new Agency(command.getName());
        this.agencyRepository.save(agency);
    }
}
