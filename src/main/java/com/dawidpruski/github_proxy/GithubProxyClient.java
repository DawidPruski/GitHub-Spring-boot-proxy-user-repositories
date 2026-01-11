package com.dawidpruski.github_proxy;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.server.ResponseStatusException;

@Component
public class GithubProxyClient {

    private final RestClient restClient;

    public GithubProxyClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<GithubRepoDTO> getUserRepositories(String username) {

        try {
            List<GithubRepoDTO> response = restClient.get()
                    .uri("/users/{username}/repos", username)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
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
            List<GithubBranchDTO> response = restClient.get()
                    .uri("/repos/{username}/{repoName}/branches", username, repoName)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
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
