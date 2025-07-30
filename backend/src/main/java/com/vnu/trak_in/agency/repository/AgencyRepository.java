package com.vnu.trak_in.agency.repository;

import com.vnu.trak_in.agency.model.Agency;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface AgencyRepository extends CrudRepository<Agency, Integer> {
    Optional<Agency> findByName(String name);

    Optional<Agency> findById(Integer id);
}
