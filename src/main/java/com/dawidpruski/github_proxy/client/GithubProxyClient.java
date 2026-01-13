package com.dawidpruski.github_proxy.client;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.server.ResponseStatusException;

import com.dawidpruski.github_proxy.dto.GithubBranchDTO;
import com.dawidpruski.github_proxy.dto.GithubRepoDTO;

@Component
public final class GithubProxyClient {

    private final RestClient restClient;

    public GithubProxyClient(final RestClient restClient) {
        this.restClient = restClient;
    }

    public List<GithubRepoDTO> getUserRepositories(final String username) {

        try {
            var response = restClient.get()
                    .uri("/users/{username}/repos", username)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<GithubRepoDTO>>() {
                    });
            return response;
        } catch (RestClientResponseException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "GitHub user not found: " + username,
                        e);
            }
            throw e;
        }
    }

    public List<GithubBranchDTO> getRepositoryBranches(String username, String repoName) {
        try {
            var response = restClient.get()
                    .uri("/repos/{username}/{repoName}/branches", username, repoName)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<GithubBranchDTO>>() {
                    });
            return response;
        } catch (RestClientResponseException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "GitHub repository not found: " + username + "/" + repoName,
                        e);
            }
            throw e;
        }
    }
}
