package com.vnu.trak_in.user.repository;

import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.user.entity.Voluntary;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;


public interface VoluntaryRepository extends CrudRepository<Voluntary, Integer> {
    Optional<Voluntary> findByIdentificationNumber(Integer identificationNumber);

    List<Voluntary> findAllByEnabled(boolean isEnabled);

    List<Voluntary> findAll();

    Optional<Voluntary> findByUsername(String username);

    default Voluntary getById(Integer id) {
        return this.findById(id).orElseThrow(() -> new EntityNotFoundException("Volunteer not found."));
    }
}
