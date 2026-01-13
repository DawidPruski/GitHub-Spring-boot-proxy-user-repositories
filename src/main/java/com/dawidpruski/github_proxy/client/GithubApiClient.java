package com.dawidpruski.github_proxy.client;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.dawidpruski.github_proxy.dto.GithubBranchDTO;
import com.dawidpruski.github_proxy.dto.GithubRepoDTO;

@HttpExchange
public interface GithubApiClient {
    @GetExchange("/users/{username}/repos")
    List<GithubRepoDTO> getUserRepositories(@PathVariable String username);

    @GetExchange("/repos/{username}/{repoName}/branches")
    List<GithubBranchDTO> getRepositoryBranches(@PathVariable String username, @PathVariable String repoName);
}
