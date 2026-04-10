package com.WorkNest.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.WorkNest.Entity.WorkFlowTransaction;
import com.WorkNest.Enum.IssueStatus;

@Repository
public interface WorkFlowTransactionREpository extends JpaRepository<WorkFlowTransaction,Long> {
	
	List<WorkFlowTransaction>findByWorkFlowId(Long workflowId);
	List<WorkFlowTransaction>findByWorkFlowIdAndFromStatus(Long workflowId, IssueStatus fromStatus);

}

