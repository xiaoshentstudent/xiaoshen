//package com.xiaoshen.xiaoshen.manager;
//
//import org.springframework.stereotype.Service;
//
//import javax.mail.*;
//import javax.mail.internet.InternetAddress;
//import javax.mail.internet.MimeMessage;
//import java.util.Properties;
//
//@Service
//public class SendEmail {
//
//	void contextLoads(String email,String code) {// HTML格式邮件正文
//		// 发件人邮箱
//		String from = "1478310672@qq.com";
//		// 收件人邮箱
//		String to = email;
//		// 邮件主题
//		String subject = "欢迎你注册小申服务！";
//		// 邮件内容
//		String content = "您的验证码为:" + code;
//
//		// SMTP服务器地址
//		String smtpHost = "smtp.qq.com";
//		// SMTP服务器端口号
//		int smtpPort = 465;
//		// 邮箱授权码
//		String authCode = "ogroexonnpwmiiac";
//
//		Properties props = new Properties();
//		// 设置邮件服务器地址和端口号
//		props.setProperty("mail.smtp.host", smtpHost);
//		props.setProperty("mail.smtp.port", String.valueOf(smtpPort));
//		// 开启SSL加密
//		props.setProperty("mail.smtp.ssl.enable", "true");
//		// 设置验证
//		props.setProperty("mail.smtp.auth", "true");
//
//		// 创建会话
//		Session session = Session.getInstance(props, new Authenticator() {
//			protected PasswordAuthentication getPasswordAuthentication() {
//				return new PasswordAuthentication(from, authCode);
//			}
//		});
//
//		try {
//			// 创建邮件
//			Message message = new MimeMessage(session);
//			message.setFrom(new InternetAddress(from));
//			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
//			message.setSubject(subject);
//			message.setText(content);
//
//			// 发送邮件
//			Transport.send(message);
//			System.out.println("邮件发送成功！");
//		} catch (MessagingException e) {
//			e.printStackTrace();
//
//		}
//	}
//}
