package com.vnu.trak_in.administration.readmodel.agency;

import com.vnu.trak_in.agency.model.Agency;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AgencyFetcher {
    private final EntityManager em;

    public AgencyFetcher(EntityManager em) {
        this.em  = em;
    }

    public List<AgencyDTO> all() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Agency> query = cb.createQuery(Agency.class);
        query.from(Agency.class);

        List<Agency> agencies = this.em.createQuery(query).getResultList();

        return agencies.stream().map(AgencyDTO::fromAgency).toList();
    }
}
