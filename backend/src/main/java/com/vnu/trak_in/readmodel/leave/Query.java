package com.vnu.trak_in.readmodel.leave;

import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;

import java.util.Optional;

public class Query {
    private final Optional<Voluntary> voluntary;
    private Optional<Manager> manager;

    public Optional<Voluntary> getVoluntary() {
        return voluntary;
    }

    public Optional<Manager> getManager() {
        return manager;
    }

    public Query(Voluntary voluntary) {
        this.manager = Optional.empty();
        this.voluntary = Optional.of(voluntary);
    }

    public Query(Manager manager) {
        this.voluntary = Optional.empty();
        this.manager = Optional.of(manager);
    }
}
