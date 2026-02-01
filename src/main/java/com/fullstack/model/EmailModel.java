package com.fullstack.model;

import java.util.Arrays;

public class EmailModel {
	private String toEmail[];
	
	private String ccEmail[];
	
	private String bccEmail[];
	
	private String emailSubject;
	
	private String emailBody;
	
	private String emailAttachment;
	
	public EmailModel() {
		// TODO Auto-generated constructor stub
	}

	public EmailModel(String[] toEmail, String[] ccEmail, String[] bccEmail, String emailSubject, String emailBody,
			String emailAttachment) {
		super();
		this.toEmail = toEmail;
		this.ccEmail = ccEmail;
		this.bccEmail = bccEmail;
		this.emailSubject = emailSubject;
		this.emailBody = emailBody;
		this.emailAttachment = emailAttachment;
	}

	@Override
	public String toString() {
		return "EmailModel [toEmail=" + Arrays.toString(toEmail) + ", ccEmail=" + Arrays.toString(ccEmail)
				+ ", bccEmail=" + Arrays.toString(bccEmail) + ", emailSubject=" + emailSubject + ", emailBody="
				+ emailBody + ", emailAttachment=" + emailAttachment + "]";
	}

	public String[] getToEmail() {
		return toEmail;
	}

	public void setToEmail(String[] toEmail) {
		this.toEmail = toEmail;
	}

	public String[] getCcEmail() {
		return ccEmail;
	}

	public void setCcEmail(String[] ccEmail) {
		this.ccEmail = ccEmail;
	}

	public String[] getBccEmail() {
		return bccEmail;
	}

	public void setBccEmail(String[] bccEmail) {
		this.bccEmail = bccEmail;
	}

	public String getEmailSubject() {
		return emailSubject;
	}

	public void setEmailSubject(String emailSubject) {
		this.emailSubject = emailSubject;
	}

	public String getEmailBody() {
		return emailBody;
	}

	public void setEmailBody(String emailBody) {
		this.emailBody = emailBody;
	}

	public String getEmailAttachment() {
		return emailAttachment;
	}

	public void setEmailAttachment(String emailAttachment) {
		this.emailAttachment = emailAttachment;
	}
	
	
}
