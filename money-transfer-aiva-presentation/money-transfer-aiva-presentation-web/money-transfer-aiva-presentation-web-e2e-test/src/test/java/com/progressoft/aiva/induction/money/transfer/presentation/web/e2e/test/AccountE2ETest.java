//package com.progressoft.aiva.induction.money.transfer.presentation.web.e2e.test;
//
//import com.progressoft.aiva.induction.money.transfer.core.account.factory.dto.AccountEntityDto;
//import com.progressoft.aiva.induction.money.transfer.presentation.web.context.spring.Main;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
//import tools.jackson.databind.ObjectMapper;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest(classes = Main.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@AutoConfigureMockMvc
//@DisplayName("Account Controller E2E Tests")
//class AccountE2ETest {
//
//	@Autowired
//	private MockMvc mockMvc;
//
//	@Autowired
//	private ObjectMapper objectMapper;
//
//	private static final String BASE_URL = "/api/v1/accounts";
//
//
//	@Test
//	@DisplayName("Should list accounts successfully")
//	void testListAccountsSuccess() throws Exception {
//		MvcResult result = mockMvc.perform(get(BASE_URL + "/"))
//				.andExpect(status().isOk())
//				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
//				.andReturn();
//
//		List<AccountEntityDto> accounts = objectMapper.readValue(
//				result.getResponse().getContentAsString(),
//				objectMapper.getTypeFactory().constructCollectionType(List.class, AccountEntityDto.class)
//		);
//
//		assertNotNull(accounts);
//		assertEquals(7, accounts.size());
//	}
//}
