package com.cassconnect.server.specification;

import com.cassconnect.server.entity.Activity;
import org.springframework.data.jpa.domain.Specification;
import com.cassconnect.server.entity.InformationTag.InformationTag;
import jakarta.persistence.criteria.Subquery;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


//https://docs.spring.io/spring-data/jpa/reference/jpa/specifications.html
//bruger Specifications

public class ActivitySpecification {

    public static Specification<Activity> filterActivities(
            LocalDate startDate,
            LocalDate endDate,
            String location,
            List<Long> groupIds,
            List<Long> tagIds) {

         return (root, query, cb) -> {

             List<Predicate> predicates = new ArrayList<>();

             if (startDate != null) {
                 predicates.add(
                         cb.greaterThanOrEqualTo(
                                 root.get("startDate"),
                                 startDate.atStartOfDay()
                         )
                 );
             }

             if (endDate != null) {
                 predicates.add(
                         cb.lessThan(
                                 root.get("startDate"),
                                 endDate.plusDays(1).atStartOfDay()
                         )
                 );
             }

             // Filter by location
             if ("at Cassiopeia".equalsIgnoreCase(location)) {
                 predicates.add(
                         cb.equal(
                                 cb.lower(root.get("location")),
                                 "selma lagerløfs vej 300, 9220 aalborg"
                         )
                 );
             }

             // Filter by multiple groups
             if (groupIds != null && !groupIds.isEmpty()) {
                 predicates.add(
                         root.get("groupId").in(groupIds)
                 );
             }

             // Filter by tag
             if (tagIds != null && !tagIds.isEmpty()) {

                 Subquery<Integer> subquery = query.subquery(Integer.class);

                 var tagRoot = subquery.from(InformationTag.class);

                 subquery.select(cb.literal(1));

                 subquery.where(
                         cb.equal(
                                 tagRoot.get("information").get("informationId"),
                                 root.get("information").get("informationId")
                         ),
                                 tagRoot.get("tag").get("tagId").in(tagIds)
                 );

                 predicates.add(cb.exists(subquery));
             }

             return cb.and(predicates.toArray(new Predicate[0]));

         };
    }
}
