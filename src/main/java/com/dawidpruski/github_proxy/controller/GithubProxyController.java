package com.dawidpruski.github_proxy.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.dawidpruski.github_proxy.dto.RepositoryResponse;
import com.dawidpruski.github_proxy.service.GithubProxyService;

@RestController
public final class GithubProxyController {

    private final GithubProxyService githubProxyService;

    public GithubProxyController(GithubProxyService githubProxyService) {
        this.githubProxyService = githubProxyService;
    }

    @GetMapping(value = "/{username}")
    public ResponseEntity<List<RepositoryResponse>> returnRepositoriesOfUser(@PathVariable String username) {
        return ResponseEntity.ok(githubProxyService.getRepositoryNameOwnerBranches(username));
    }
}
