package com.vnu.trak_in;

import com.vnu.trak_in.builder.ManagerBuilder;
import com.vnu.trak_in.builder.VoluntaryBuilder;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.ManagerRepository;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Transactional
abstract public class AbstractIntegrationTestCase {
    @Autowired
    protected VoluntaryRepository voluntaryRepository;

    @Autowired
    private ManagerRepository managerRepository;

    protected Manager loadManagerFixture(ManagerBuilder builder) {
        Manager manager = builder.build();
        this.managerRepository.save(manager);

        return manager;
    }

    protected Voluntary loadVoluntaryFixture(VoluntaryBuilder builder) {
        Voluntary voluntary = builder.build();
        this.voluntaryRepository.save(voluntary);

        return voluntary;
    }
}
