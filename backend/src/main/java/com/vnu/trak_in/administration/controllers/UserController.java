package com.vnu.trak_in.administration.controllers;

import com.vnu.trak_in.administration.dto.CreateManagerDTO;
import com.vnu.trak_in.administration.dto.CreateVoluntaryDTO;
import com.vnu.trak_in.administration.dto.UserDTO;
import com.vnu.trak_in.administration.dto.VoluntaryDTO;
import com.vnu.trak_in.administration.usecase.addvoluntary.Command;
import com.vnu.trak_in.administration.usecase.addvoluntary.Handler;
import com.vnu.trak_in.user.entity.Role;
import com.vnu.trak_in.user.repository.UserRepository;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping("/api/admin/user")
public class UserController {
    private final UserRepository repository;
    private final VoluntaryRepository volunteerRepository;
    private final Handler addVoluntaryHandler;
    private final com.vnu.trak_in.administration.usecase.addmanager.Handler addManagerHandler;

    public UserController(UserRepository repository, Handler addVoluntaryHandler, com.vnu.trak_in.administration.usecase.addmanager.Handler addManagerHandler, VoluntaryRepository volunteerRepository) {
        this.repository = repository;
        this.addVoluntaryHandler = addVoluntaryHandler;
        this.addManagerHandler = addManagerHandler;
        this.volunteerRepository = volunteerRepository;
    }

    @GetMapping("/administrators")
    public Iterable<UserDTO> administrators() {
        return UserDTO.fromUsers(this.repository.findByAuthority(Role.ADMINISTRATOR.name));
    }

    @GetMapping("/voluntaries")
    public List<VoluntaryDTO> volunteers() {
        return this.volunteerRepository.findAll().stream().map(VoluntaryDTO::fromVoluntary).toList();
    }

    @PostMapping("/voluntaries/add")
    public ResponseEntity<Void> addVoluntary(@RequestBody @Valid CreateVoluntaryDTO request) {
        this.addVoluntaryHandler.handle(new Command(request.getFirstName(), request.getLastName(), request.getUserName(), request.getSex(), request.getIdentificationNumber(),
                request.getPassword(), request.getRegionalUnit(), request.getEodDate(), request.getContractDuration(), request.getDutyStation(),
                request.getEodAtDutyStation(), request.getHostAgency(), request.getPlaceOfHomeLeave(), request.getManagerId()));

        return ResponseEntity.status(HttpStatus.CREATED).build();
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
}
