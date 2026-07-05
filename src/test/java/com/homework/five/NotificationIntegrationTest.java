package com.homework.five;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.web.servlet.MockMvc;

import com.homework.five.event.UserEventName;
import com.homework.five.event.UserNotificationEvent;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

@SpringBootTest()
@AutoConfigureMockMvc
public class NotificationIntegrationTest {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	private UserEventListener listener;

	@MockBean
	JavaMailSender mailSender;

	@Test
	void shouldSendEmailViaRest() throws Exception {
		mockMvc.perform(post("/notifications/email").contentType(MediaType.APPLICATION_JSON).content("""
				{
				  "eventName": "CREATED",
				  "email": "test@test.com"
				}
				""")).andExpect(status().isOk());

		verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
	}

	@Test
	void shouldSendEmailViaKafka() {

		listener.listen(new UserNotificationEvent(UserEventName.DELETED, "test@test.com"));

		verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
	}
}
