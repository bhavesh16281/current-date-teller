package com.bhavesh16281.current_date_teller.repository;

import com.bhavesh16281.current_date_teller.entity.ApiLogs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrentDateRepository extends JpaRepository<ApiLogs, Long> {
}
