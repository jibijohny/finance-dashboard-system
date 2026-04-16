package com.finance.in.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TransactionDto 
{
	private Long id;
	
	@NotNull(message = "User ID is required")
	private Long userId;
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userid) {
		this.userId = userid;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@NotNull(message = "Amount is required")
	@Positive
	private Double amount;
	
	@NotBlank(message = "Type is required")
	private String type;
	
	@NotNull(message = "Date is required")
	private LocalDate date;
	
	private String category;
	private String notes;
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	
}
