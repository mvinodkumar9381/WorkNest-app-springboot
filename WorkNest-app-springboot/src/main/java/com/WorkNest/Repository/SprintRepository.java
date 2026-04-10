package com.WorkNest.Repository;

import com.WorkNest.Entity.Sprint;
import com.WorkNest.Enum.SprintState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SprintRepository extends JpaRepository<Sprint, Long> {
    List<Sprint> findByProjectId(Long projectId);
    List<Sprint> findByState(SprintState state);
}