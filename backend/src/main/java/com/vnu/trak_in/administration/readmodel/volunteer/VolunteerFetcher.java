package com.vnu.trak_in.administration.readmodel.volunteer;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.vnu.trak_in.administration.dto.VoluntaryDTO;
import com.vnu.trak_in.user.entity.Voluntary;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Repository
public class VolunteerFetcher {
    private final EntityManager em;

    public VolunteerFetcher(EntityManager em) {
        this.em = em;
    }

    public List<VoluntaryDTO> search(Filter filter) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Voluntary> query = cb.createQuery(Voluntary.class);

        Root<Voluntary> voluntary = query.from(Voluntary.class);

        if (filter.getFirstName() != null) {
            Predicate firstName = cb.equal(voluntary.get("firstName"), filter.getFirstName());
            query.where(firstName);
        }

        if (filter.getLastName() != null) {
            Predicate lastname = cb.equal(voluntary.get("lastName"), filter.getLastName());
            query.where(lastname);
        }

        if (filter.getIsEnabled() == IsEnabled.YES) {
            Predicate status = cb.equal(voluntary.get("enabled"), true);
            query.where(status);
        }

        if (filter.getIsEnabled() == IsEnabled.NO) {
            Predicate status = cb.equal(voluntary.get("enabled"), false);
            query.where(status);
        }

        if (filter.getDutyStation() != null) {
            Predicate dutyStation = cb.equal(voluntary.get("contract").get("dutyStation"), filter.getDutyStation());
            query.where(dutyStation);
        }

        List<Voluntary> volunteers = this.em.createQuery(query).getResultList();

        return volunteers.stream().map(VoluntaryDTO::fromVoluntary).toList();
    }

}
