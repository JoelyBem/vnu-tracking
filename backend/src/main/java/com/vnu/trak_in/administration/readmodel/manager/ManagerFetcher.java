package com.vnu.trak_in.administration.readmodel.manager;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.vnu.trak_in.administration.dto.ManagerDTO;
import com.vnu.trak_in.user.entity.Manager;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Repository
public class ManagerFetcher {
    private final EntityManager em;

    public ManagerFetcher(EntityManager em) {
        this.em = em;
    }

    public List<ManagerDTO> search(ManagerFilter filter) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Manager> query = cb.createQuery(Manager.class);
        Root<Manager> manager = query.from(Manager.class);

        List<Predicate> predicates = new ArrayList<>();

        if (filter.getFirstName() != null) {
            predicates.add(cb.equal(manager.get("firstName"), filter.getFirstName()));
        }

        if (filter.getLastName() != null) {
            predicates.add(cb.equal(manager.get("lastName"), filter.getLastName()));
        }

        if (filter.getUserName() != null) {
            predicates.add(cb.equal(manager.get("username"), filter.getUserName()));
        }

        if (filter.getHostAgencyId() != null) {
            predicates.add(cb.equal(manager.get("hostAgency").get("id"), filter.getHostAgencyId()));
        }


        if (filter.getIsEnabled() == IsEnabled.YES) {
            predicates.add(cb.equal(manager.get("enabled"), true));
        } else if (filter.getIsEnabled() == IsEnabled.NO) {
            predicates.add(cb.equal(manager.get("enabled"), false));
        }

        if (!predicates.isEmpty()) {
            query.where(cb.and(predicates.toArray(new Predicate[0])));
        }

        List<Manager> results = em.createQuery(query).getResultList();

        return results.stream().map(ManagerDTO::fromManager).toList();
    }
}
