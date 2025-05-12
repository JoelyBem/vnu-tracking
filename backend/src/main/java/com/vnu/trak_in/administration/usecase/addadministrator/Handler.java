package com.vnu.trak_in.administration.usecase.addadministrator;

import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.user.entity.User;
import com.vnu.trak_in.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service("add_administrator")
final public class Handler {
    private final UserRepository userRepository;

    public Handler (UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void handle(Command command) throws RuntimeException {
        User user = this.userRepository.findByUsername(command.userName()).orElse(null);
        if (user != null) {
            throw new RuntimeException(String.format("User with username %s already exists", command.userName()));
        }
        user = this.userRepository.findByIdentificationNumber(command.identificationNumber()).orElse(null);
        if (user != null) {
            throw new RuntimeException(String.format("User with identification number %d already exists", command.identificationNumber()));
        }

        user = UserFactory.makeAdministrator(command.firstName(), command.lastName(), command.userName(), command.identificationNumber(), command.password());
        this.userRepository.save(user);
    }
}
