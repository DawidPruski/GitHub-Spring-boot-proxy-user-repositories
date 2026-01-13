package com.dawidpruski.github_proxy.dto;

import java.util.List;

public record RepositoryResponse(String repositoryName, String login,
        List<BranchResponse> branches) {
}