package com.test1;

public class DocumentDesctructionApproval {
	private long approvalId;
	private long cycleId;
	private String approverName;
	private String approverRole;
	private String approvalStatus;
	private String approvalDate;
	private String comments;
	private long approvedDocumentsCount;
	private long rejectedDocumentCount;
	private String reviewedBy;
	private String reviewedString;
	private String finalizedBy;
	private String finalizedString;
	private String auditReference;

	public DocumentDesctructionApproval() {

	}

	public DocumentDesctructionApproval(long approvalId, long cycleId, String approverName, String approverRole,
			String approvalStatus, String approvalDate, String comments, long approvedDocumentsCount,
			long rejectedDocumentCount, String reviewedBy, String reviewedString, String finalizedBy,
			String finalizedString, String auditReference) {
		super();
		this.approvalId = approvalId;
		this.cycleId = cycleId;
		this.approverName = approverName;
		this.approverRole = approverRole;
		this.approvalStatus = approvalStatus;
		this.approvalDate = approvalDate;
		this.comments = comments;
		this.approvedDocumentsCount = approvedDocumentsCount;
		this.rejectedDocumentCount = rejectedDocumentCount;
		this.reviewedBy = reviewedBy;
		this.reviewedString = reviewedString;
		this.finalizedBy = finalizedBy;
		this.finalizedString = finalizedString;
		this.auditReference = auditReference;
	}

	public long getApprovalId() {
		return approvalId;
	}

	public void setApprovalId(long approvalId) {
		this.approvalId = approvalId;
	}

	public long getCycleId() {
		return cycleId;
	}

	public void setCycleId(long cycleId) {
		this.cycleId = cycleId;
	}

	public String getApproverName() {
		return approverName;
	}

	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}

	public String getApproverRole() {
		return approverRole;
	}

	public void setApproverRole(String approverRole) {
		this.approverRole = approverRole;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(String approvalDate) {
		this.approvalDate = approvalDate;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public long getApprovedDocumentsCount() {
		return approvedDocumentsCount;
	}

	public void setApprovedDocumentsCount(long approvedDocumentsCount) {
		this.approvedDocumentsCount = approvedDocumentsCount;
	}

	public long getRejectedDocumentCount() {
		return rejectedDocumentCount;
	}

	public void setRejectedDocumentCount(long rejectedDocumentCount) {
		this.rejectedDocumentCount = rejectedDocumentCount;
	}

	public String getReviewedBy() {
		return reviewedBy;
	}

	public void setReviewedBy(String reviewedBy) {
		this.reviewedBy = reviewedBy;
	}

	public String getReviewedString() {
		return reviewedString;
	}

	public void setReviewedString(String reviewedString) {
		this.reviewedString = reviewedString;
	}

	public String getFinalizedBy() {
		return finalizedBy;
	}

	public void setFinalizedBy(String finalizedBy) {
		this.finalizedBy = finalizedBy;
	}

	public String getFinalizedString() {
		return finalizedString;
	}

	public void setFinalizedString(String finalizedString) {
		this.finalizedString = finalizedString;
	}

	public String getAuditReference() {
		return auditReference;
	}

	public void setAuditReference(String auditReference) {
		this.auditReference = auditReference;
	}

}
