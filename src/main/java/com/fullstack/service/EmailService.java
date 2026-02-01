package com.fullstack.service;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.fullstack.model.EmailModel;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
	private String fromEmail;
	public void sendEmail(EmailModel emailModel) throws MessagingException
	{
		MimeMessage mimeMessage=javaMailSender.createMimeMessage();
		
		MimeMessageHelper mimeMessageHelper=new MimeMessageHelper(mimeMessage,true);
		
		mimeMessageHelper.setFrom(fromEmail);
		
		mimeMessageHelper.setTo(emailModel.getToEmail());
		
		mimeMessageHelper.setCc(emailModel.getCcEmail());
		
		mimeMessageHelper.setBcc(emailModel.getBccEmail());
	
		mimeMessageHelper.setSubject(emailModel.getEmailSubject());
		
		mimeMessageHelper.setText(emailModel.getEmailBody());
		
		FileSystemResource fileSystemResource=new FileSystemResource(new File(emailModel.getEmailAttachment()));
		
		mimeMessageHelper.addAttachment(fileSystemResource.getFilename(),fileSystemResource);
		
		javaMailSender.send(mimeMessage);
		
		System.out.println("Email Send Successfully");
	}
}
