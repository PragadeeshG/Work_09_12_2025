package com.test1;

public class DocumentDestructionCycle {
	private long cycleId;
	private String cycleName;
	private String documentType;
	private String retentionCategory;
	private String scheduledDate;
	private String initiatedBy;
	private long totalDocuments;
	private long eligibleDocuments;
	private long ineligibleDocuments;
	private String cycleStatus;
	private String reviewDeadline;
	private String destructionMethod;
	private String remarks;

	public DocumentDestructionCycle() {

	}

	public DocumentDestructionCycle(long cycleId, String cycleName, String documentType, String retentionCategory,
			String scheduledDate, String initiatedBy, long totalDocuments, long eligibleDocuments,
			long ineligibleDocuments, String cycleStatus, String reviewDeadline, String destructionMethod,
			String remarks) {
		super();
		this.cycleId = cycleId;
		this.cycleName = cycleName;
		this.documentType = documentType;
		this.retentionCategory = retentionCategory;
		this.scheduledDate = scheduledDate;
		this.initiatedBy = initiatedBy;
		this.totalDocuments = totalDocuments;
		this.eligibleDocuments = eligibleDocuments;
		this.ineligibleDocuments = ineligibleDocuments;
		this.cycleStatus = cycleStatus;
		this.reviewDeadline = reviewDeadline;
		this.destructionMethod = destructionMethod;
		this.remarks = remarks;
	}

	public long getCycleId() {
		return cycleId;
	}

	public void setCycleId(long cycleId) {
		this.cycleId = cycleId;
	}

	public String getCycleName() {
		return cycleName;
	}

	public void setCycleName(String cycleName) {
		this.cycleName = cycleName;
	}

	public String getDocumentType() {
		return documentType;
	}

	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}

	public String getRetentionCategory() {
		return retentionCategory;
	}

	public void setRetentionCategory(String retentionCategory) {
		this.retentionCategory = retentionCategory;
	}

	public String getScheduledDate() {
		return scheduledDate;
	}

	public void setScheduledDate(String scheduledDate) {
		this.scheduledDate = scheduledDate;
	}

	public String getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(String initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public long getTotalDocuments() {
		return totalDocuments;
	}

	public void setTotalDocuments(long totalDocuments) {
		this.totalDocuments = totalDocuments;
	}

	public long getEligibleDocuments() {
		return eligibleDocuments;
	}

	public void setEligibleDocuments(long eligibleDocuments) {
		this.eligibleDocuments = eligibleDocuments;
	}

	public long getIneligibleDocuments() {
		return ineligibleDocuments;
	}

	public void setIneligibleDocuments(long ineligibleDocuments) {
		this.ineligibleDocuments = ineligibleDocuments;
	}

	public String getCycleStatus() {
		return cycleStatus;
	}

	public void setCycleStatus(String cycleStatus) {
		this.cycleStatus = cycleStatus;
	}

	public String getReviewDeadline() {
		return reviewDeadline;
	}

	public void setReviewDeadline(String reviewDeadline) {
		this.reviewDeadline = reviewDeadline;
	}

	public String getDestructionMethod() {
		return destructionMethod;
	}

	public void setDestructionMethod(String destructionMethod) {
		this.destructionMethod = destructionMethod;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
