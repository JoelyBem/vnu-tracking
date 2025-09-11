package com.vnu.trak_in.user.repository;

import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.user.entity.Manager;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ManagerRepository extends CrudRepository<Manager, Integer> {
    Optional<Manager> findByIdentificationNumber(Integer identificationNumber);

    default Manager getById(Integer id) {
        Optional<Manager> manager = this.findById(id);
        if (manager.isEmpty()) {
            throw new EntityNotFoundException("Manager not found.");
        }

        return manager.get();
    }

    Optional<Manager> findByUsername(String username);

    default Manager getByUsername(String username) {
        Optional<Manager> manager = this.findByUsername(username);
        if (manager.isEmpty()) {
            throw new EntityNotFoundException("Manager not found.");
        }

        return manager.get();
    }
}
