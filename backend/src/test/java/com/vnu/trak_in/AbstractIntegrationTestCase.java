package com.vnu.trak_in;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.agency.repository.AgencyRepository;
import com.vnu.trak_in.builder.AgencyBuilder;
import com.vnu.trak_in.builder.ManagerBuilder;
import com.vnu.trak_in.builder.VoluntaryBuilder;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.ManagerRepository;
import com.vnu.trak_in.user.repository.VoluntaryRepository;

import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional
abstract public class AbstractIntegrationTestCase {
    @Autowired
    protected VoluntaryRepository voluntaryRepository;

    @Autowired
    private ManagerRepository managerRepository;

    @Autowired
    protected AgencyRepository agencyRepository;

    protected Manager loadManagerFixture(ManagerBuilder builder) {
        Manager manager = builder.build();
        this.managerRepository.save(manager);

        return manager;
    }

    protected Agency loadAgencyFixture(AgencyBuilder builder) {
        Agency agency = builder.build();
        this.agencyRepository.save(agency);

        return agency;
    }

    protected Voluntary loadVoluntaryFixture(VoluntaryBuilder builder) {
        Voluntary voluntary = builder.build();
        this.voluntaryRepository.save(voluntary);

        return voluntary;
    }
}
