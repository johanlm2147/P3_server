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
            Long groupId,
            Long tagId) {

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

             if (location != null && !location.isBlank()) {
                 predicates.add(
                         cb.like(
                                 cb.lower(root.get("location")),
                                 "%" + location.toLowerCase() + "%"
                         )
                 );
             }

             if (groupId != null) {
                 predicates.add(
                         cb.equal(root.get("groupId"), groupId)
                 );
             }

             // Filter by tag
             if (tagId != null) {

                 Subquery<Integer> subquery = query.subquery(Integer.class);

                 var tagRoot = subquery.from(InformationTag.class);

                 subquery.select(cb.literal(1));

                 subquery.where(
                         cb.equal(
                                 tagRoot.get("information").get("informationId"),
                                 root.get("information").get("informationId")
                         ),
                         cb.equal(
                                 tagRoot.get("tag").get("tagId"),
                                 tagId
                         )
                 );

                 predicates.add(cb.exists(subquery));
             }

             return cb.and(predicates.toArray(new Predicate[0]));

         };
    }
}
