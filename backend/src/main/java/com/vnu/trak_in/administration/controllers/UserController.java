package com.vnu.trak_in.administration.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vnu.trak_in.administration.controllers.requests.AddAgencyRequest;
import com.vnu.trak_in.administration.dto.CreateManagerDTO;
import com.vnu.trak_in.administration.dto.CreateVoluntaryDTO;
import com.vnu.trak_in.administration.dto.ManagerDTO;
import com.vnu.trak_in.administration.dto.UserDTO;
import com.vnu.trak_in.administration.dto.VoluntaryDTO;
import com.vnu.trak_in.administration.readmodel.agency.AgencyDTO;
import com.vnu.trak_in.administration.readmodel.agency.AgencyFetcher;
import com.vnu.trak_in.administration.readmodel.manager.ManagerFetcher;
import com.vnu.trak_in.administration.readmodel.manager.ManagerFilter;
import com.vnu.trak_in.administration.readmodel.volunteer.Filter;
import com.vnu.trak_in.administration.readmodel.volunteer.IsEnabled;
import com.vnu.trak_in.administration.readmodel.volunteer.VolunteerFetcher;
import com.vnu.trak_in.administration.usecase.addvoluntary.Command;
import com.vnu.trak_in.administration.usecase.addvoluntary.Handler;
import com.vnu.trak_in.user.entity.Role;
import com.vnu.trak_in.user.repository.UserRepository;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/admin/user")
public class UserController {
    private final UserRepository repository;
    private final VolunteerFetcher volunteerFetcher;
    private final Handler addVoluntaryHandler;
    private final com.vnu.trak_in.administration.usecase.addmanager.Handler addManagerHandler;
    private final AgencyFetcher agencyFetcher;
    private com.vnu.trak_in.agency.usecase.AddAgency.Handler addAgencyHandler;
    private final ManagerFetcher managerFetcher;

    public UserController(
            UserRepository repository,
            Handler addVoluntaryHandler,
            com.vnu.trak_in.administration.usecase.addmanager.Handler addManagerHandler,
            VolunteerFetcher volunteerFetcher,
            AgencyFetcher agencyFetcher,
            ManagerFetcher managerFetcher,
            com.vnu.trak_in.agency.usecase.AddAgency.Handler addAgencyHandler
    ) {
        this.repository = repository;
        this.addVoluntaryHandler = addVoluntaryHandler;
        this.addManagerHandler = addManagerHandler;
        this.volunteerFetcher = volunteerFetcher;
        this.agencyFetcher = agencyFetcher;
        this.managerFetcher = managerFetcher;
        this.addAgencyHandler = addAgencyHandler;
    }

    @GetMapping("/administrators")
    public Iterable<UserDTO> administrators() {
        return UserDTO.fromUsers(this.repository.findByAuthority(Role.ADMINISTRATOR.name));
    }

    @GetMapping("/voluntaries")
    public List<VoluntaryDTO> volunteers(
            @RequestParam(name = "first_name", required = false)String firstName,
            @RequestParam(name = "last_name", required = false)String lastName,
            @RequestParam(name = "is_enabled", required = false)IsEnabled isEnabled,
            @RequestParam(name = "duty_station", required = false)String dutyStation
            ) {
        return this.volunteerFetcher.search(new Filter(firstName, lastName, isEnabled, dutyStation));
    }

    @PostMapping("/voluntaries/add")
    public ResponseEntity<Void> addVoluntary(@RequestBody @Valid CreateVoluntaryDTO request) {
        this.addVoluntaryHandler.handle(new Command(request.getFirstName(), request.getLastName(), request.getUserName(), request.getSex(), request.getIdentificationNumber(),
                request.getPassword(), request.getRegionalUnit(), request.getEodDate(), request.getContractDuration(), request.getDutyStation(),
                request.getEodAtDutyStation(), request.getHostAgencyId(), request.getPlaceOfHomeLeave(), request.getManagerId()));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/Allmanagers")
    public List<ManagerDTO> managers(
            @RequestParam(name = "first_name", required = false) String firstName,
            @RequestParam(name = "last_name", required = false) String lastName,
            @RequestParam(name = "user_name", required = false) String userName,
            @RequestParam(name = "host_agency", required = false) String hostAgency,
            @RequestParam(name = "is_enabled", required = false) com.vnu.trak_in.administration.readmodel.manager.IsEnabled isEnabled
    ) {
        return this.managerFetcher.search(new ManagerFilter(firstName, lastName, userName, hostAgency, isEnabled));
    }

    @GetMapping("/managers")
    public Iterable<UserDTO> managers() {
        return UserDTO.fromUsers(this.repository.findByAuthority(Role.MANAGER.name));
    }

    @PostMapping("/managers/add")
    public ResponseEntity<Void> addManager(@RequestBody @Valid CreateManagerDTO request) {
        this.addManagerHandler.handle(new com.vnu.trak_in.administration.usecase.addmanager.Command(request.getFirstName(), request.getLastName(), request.getUserName(), request.getSex(),
                request.getIdentificationNumber(), request.getPassword(), request.getHostAgency()));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/agencies")
    public List<AgencyDTO> agencies() {
        return this.agencyFetcher.all();
    }

    @PostMapping("/agencies/add")
    public ResponseEntity<Void> addAgency(@RequestBody @Valid AddAgencyRequest request) {
        this.addAgencyHandler.handle(new com.vnu.trak_in.agency.usecase.AddAgency.Command(request.getName()));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

