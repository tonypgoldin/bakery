package com.cakefactory;

import com.cakefactory.persistence.TestDatabaseConfiguration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ActiveProfiles("local")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
@AutoConfigureMockMvc
@Import(TestDatabaseConfiguration.class)
@Sql(
		scripts = {"/sql/schema.sql","/sql/data.sql"},
		executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class IndexControllerIT {
	@Autowired
	MockMvc mockMvc;

	@Test
	@DisplayName("index page returns the landing page")
	void returnsLandingPage() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/"))
			.andExpect(status().isOk())
			.andExpect(view().name("index"))
				.andExpectAll(content().string(containsString("Victoria Sponge")))
				.andExpectAll(content().string(containsString("Carrot Cake")))
				.andExpectAll(content().string(containsString("Red Velvet")))
				.andExpectAll(content().string(containsString("Chocolate Croissant")))
				.andExpectAll(content().string(containsString("All Butter Croissant")))
				.andExpectAll(content().string(containsString("Fresh Baguette")))
			.andExpect(content().string(containsString("Cake Factory"))).andDo(print());
	}
}
