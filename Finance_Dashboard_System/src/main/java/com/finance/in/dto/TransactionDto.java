package com.finance.in.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TransactionDto 
{
	@NotNull(message = "User ID is required")
	private int userid;
	
	public int getuserId() {
		return userid;
	}
	public void setId(int userid) {
		this.userid = userid;
	}
	@NotNull(message = "Amount is required")
	@Positive
	private double amount;
	
	@NotBlank(message = "Type is required")
	private String type;
	
	@NotNull(message = "Date is required")
	private LocalDate date;
	
	private String category;
	private String notes;
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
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
