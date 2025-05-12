package com.vnu.trak_in.user.repository;

import com.vnu.trak_in.user.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer> {
    Optional<User> findByUsername(String username);

    Optional<User> findByIdentificationNumber(Integer identificationNumber);

    Iterable<User> findByAuthority(String authority);

    @Query(value = "SELECT NEXTVAL('users_sequence')", nativeQuery = true)
    Integer getNextSequenceValue();
}
