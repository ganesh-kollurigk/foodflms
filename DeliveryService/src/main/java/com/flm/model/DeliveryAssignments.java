package com.flm.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="delivery_assignments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAssignments {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long deliveryAssignmentId;
	
	private long orderId;
		
	private String status;
	
	private String assignedTime;
	
	@ManyToOne
	@JoinColumn(name="delivery_person_id",nullable = false)
	private DeliveryPerson deliveryPerson;
	
	
	

}
