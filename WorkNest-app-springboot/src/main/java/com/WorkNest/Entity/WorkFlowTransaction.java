package com.WorkNest.Entity;

import java.util.HashSet;
import java.util.Set;

import com.WorkNest.Enum.IssueStatus;
import com.WorkNest.Enum.Role;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.CollectionTable;

@Entity
@Table(name="work_folw_transactions",indexes= {@Index(name="idx_wf_from_to",columnList="workflow_id,fromStatus,toStatus")})
public class WorkFlowTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="workflow_id",nullable=false)
	private WorkFlow workFlow;
	
	@Column(nullable=false)
	private IssueStatus fromStatus;
	
	@Column(nullable=false)
	private IssueStatus toStatus;
	
	private String name;
	
	@ElementCollection(fetch = FetchType.EAGER, targetClass = com.TaskManagement2.Enum.Role.class)
	@CollectionTable(name = "workflow_allowed_roles")
	@Enumerated(EnumType.STRING)
	private Set<Role>allowedRole= new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

	public WorkFlow getWorkFlow() {
		return workFlow;
	}

	public void setWorkFlow(WorkFlow workFlow) {
		this.workFlow = workFlow;
	}

	public IssueStatus getFromStatus() {
		return fromStatus;
	}

	public void setFromStatus(IssueStatus fromStatus) {
		this.fromStatus = fromStatus;
	}

	public IssueStatus getToStatus() {
		return toStatus;
	}

	public void setToStatus(IssueStatus toStatus) {
		this.toStatus = toStatus;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<Role> getAllowedRole() {
		return allowedRole;
	}

	public void setAllowedRole(Set<Role> allowedRole) {
		this.allowedRole = allowedRole;
	}

}