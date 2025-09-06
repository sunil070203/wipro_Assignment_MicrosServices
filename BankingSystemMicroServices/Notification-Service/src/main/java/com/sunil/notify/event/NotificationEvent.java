package com.sunil.notify.event;

import lombok.Data;

@Data

	public class NotificationEvent {
	    private String type; // e.g., ACCOUNT_CREATED, TRANSACTION_DEPOSIT
	    private String accountId;
	    private String details;
	    private String recipientEmail;
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public String getAccountId() {
			return accountId;
		}
		public void setAccountId(String accountId) {
			this.accountId = accountId;
		}
		public String getDetails() {
			return details;
		}
		public void setDetails(String details) {
			this.details = details;
		}
		public String getRecipientEmail() {
			return recipientEmail;
		}
		public void setRecipientEmail(String recipientEmail) {
			this.recipientEmail = recipientEmail;
		}
}