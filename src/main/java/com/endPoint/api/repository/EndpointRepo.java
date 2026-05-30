package com.endPoint.api.repository;

import com.endPoint.api.entity.EndPointEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EndpointRepo extends JpaRepository<EndPointEntity, Long> {
}
