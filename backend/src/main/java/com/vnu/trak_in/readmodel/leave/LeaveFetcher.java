package com.vnu.trak_in.readmodel.leave;

import com.vnu.trak_in.leave.entity.Request;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Stream;

@Repository
public class LeaveFetcher {
    private final EntityManager em;
    private final JdbcClient client;

    public LeaveFetcher(EntityManager em, JdbcClient client) {
        this.em = em;
        this.client = client;
    }

    public List<LeaveDTO> all(Query query) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Request> cq = cb.createQuery(Request.class);

        Root<Request> request = cq.from(Request.class);

        if (query.getVoluntary().isPresent()) {
            Predicate volunteer = cb.equal(request.get("voluntary"), query.getVoluntary().get());
            cq.where(volunteer);
        }

        if (query.getManager().isPresent()) {
            List<Integer> volunteerIds = this.client.sql(
                    "SELECT id FROM voluntaries WHERE manager_id = ? "
            ).param(query.getManager().get().getId())
                    .query((rs, rowNum) -> rs.getInt("id")).list();

            cq.where(request.get("voluntary").get("id").in(volunteerIds));
        }

        Stream<Request> requests = this.em.createQuery(cq).getResultStream();

        return requests.map(LeaveDTO::fromRequest).toList();
    }
}
