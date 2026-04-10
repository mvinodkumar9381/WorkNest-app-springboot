package com.WorkNest.Controller;


import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.WorkNest.Entity.WorkFlow;
import com.WorkNest.Entity.WorkFlowTransaction;
import com.WorkNest.Enum.IssueStatus;
import com.WorkNest.Enum.Role;
import com.WorkNest.Service.WorkFlowService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/workflows")

@RequiredArgsConstructor
public class WorkflowController {

	@Autowired
	private WorkFlowService workFlowService;
	
	@PostMapping("/create")
	public ResponseEntity<WorkFlow>create(@RequestBody WorkFlow wf){
		return ResponseEntity.ok(workFlowService.createWorkFlow(wf));
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<WorkFlow>>getAll(){
		return ResponseEntity.ok(workFlowService.getAllWorkFlowList());
	}
	@GetMapping("/{id}")
	public ResponseEntity<WorkFlow>getById(@PathVariable Long id){
		return ResponseEntity.ok(workFlowService.workFlowGetById(id));
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<WorkFlow>update(@PathVariable Long id,@RequestBody WorkFlow wf){
		return ResponseEntity.ok(workFlowService.updateWorkFlow(id, wf));
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String>delete(@PathVariable Long id){
		workFlowService.deleteWorkFlow(id);
		return ResponseEntity.ok("Deleted");
	}
	
	@GetMapping("/{id}/transaction/{from}")
	public ResponseEntity<List<WorkFlowTransaction>> allowed(@PathVariable Long id,@RequestParam IssueStatus fromStatus){
		return ResponseEntity.ok(workFlowService.allowedTransactions(id, fromStatus));
	}
	
	@PostMapping("/{id}/valid-transaction")
	public ResponseEntity<Boolean>validTransactions(@PathVariable Long workFlowId,
			                                        @RequestParam IssueStatus fromStatus,
			                                        @RequestParam IssueStatus toStatus,
			                                        @RequestBody Set<Role>userRoles){
		boolean allowed= workFlowService.isTransactionsAllowed(workFlowId, fromStatus, toStatus, userRoles);
		
		return ResponseEntity.ok(allowed);
	}
	@GetMapping("/name")
	public ResponseEntity<Optional<WorkFlow>> getName(@PathVariable String workFlowName){
		return ResponseEntity.ok(workFlowService.findByName(workFlowName));
	}
	
}