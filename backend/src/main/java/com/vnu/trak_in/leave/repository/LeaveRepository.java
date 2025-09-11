package com.vnu.trak_in.leave.repository;

import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.leave.entity.Request;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface LeaveRepository extends CrudRepository<Request, Integer> {
    default Request getById(Integer id) {
        Optional<Request> request = this.findById(id);
        if (request.isEmpty()) {
            throw new EntityNotFoundException("Leave request not found.");
        }

        return request.get();
    }
}