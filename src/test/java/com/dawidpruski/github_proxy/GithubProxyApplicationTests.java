package com.dawidpruski.github_proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import com.github.tomakehurst.wiremock.junit5.WireMockTest;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.hasSize;

@SpringBootTest
@WireMockTest(httpPort = 8081)
@AutoConfigureMockMvc
class GithubProxyApplicationTests {

	@Autowired
	MockMvc mockMvc;

	@BeforeEach
	void wiremockClientTargetsCorrectPort() {
		configureFor("localhost", 8081);
	}

	@Test
	void returnListsOnlyNonForkReposWithBranchesAndLastCommitSha() throws Exception {
		stubFor(get(urlEqualTo("/users/userExists/repos")).willReturn(okJson("""
				[
					{ "name": "Repo",   "fork": false, "owner": { "login": "userExists" } },
					{ "name": "Repo-fork", "fork": true,  "owner": { "login": "userExists" } }
				]
				""")));

		stubFor(get(urlEqualTo("/repos/userExists/Repo/branches")).willReturn(okJson("""
				[
					{ "name": "main", "commit": { "sha": "abc123" } }
				]
				""")));

		mockMvc.perform(MockMvcRequestBuilders.get("/userExists").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$", hasSize(1)))
				.andExpect(jsonPath("$[0].repositoryName").value("Repo"))
				.andExpect(jsonPath("$[0].login").value("userExists"))
				.andExpect(jsonPath("$[0].branches", hasSize(1)))
				.andExpect(jsonPath("$[0].branches[0].name").value("main"))
				.andExpect(jsonPath("$[0].branches[0].lastCommitSha").value("abc123"));
	}

	@Test
	void returns404InExpectedFormatWhenGithubUserDoesNotExist() throws Exception {
		stubFor(get(urlEqualTo("/users/userdoesntexists12131312/repos"))
				.willReturn(aResponse().withStatus(404)));

		mockMvc.perform(MockMvcRequestBuilders.get("/userdoesntexists12131312").accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isNotFound())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.status").value(404))
				.andExpect(jsonPath("$.message").value("GitHub user not found: userdoesntexists12131312"));
	}
}
