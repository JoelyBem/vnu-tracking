package com.vnu.trak_in.user.repository;

import com.vnu.trak_in.user.entity.Manager;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ManagerRepository extends CrudRepository<Manager, Integer> {
    Optional<Manager> findByIdentificationNumber(Integer identificationNumber);
}
