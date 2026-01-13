package com.dawidpruski.github_proxy.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.dawidpruski.github_proxy.client.GithubApiClient;
import com.dawidpruski.github_proxy.dto.BranchResponse;
import com.dawidpruski.github_proxy.dto.RepositoryResponse;

@Service
public final class GithubProxyService {

    private final GithubApiClient githubApiClient;

    public GithubProxyService(final GithubApiClient githubApiClient) {
        this.githubApiClient = githubApiClient;
    }

    public List<RepositoryResponse> getRepositoryNameOwnerBranches(final String username) {

        var gitHubResponse = githubApiClient.getUserRepositories(username);

        return gitHubResponse.stream().filter(repo -> Boolean.FALSE.equals(repo.fork())).map(repo -> {
            var repositoryName = repo.name();
            var login = repo.owner().login();
            var branches = githubApiClient.getRepositoryBranches(login, repositoryName);
            var branchResponse = branches.stream()
                    .map(branch -> new BranchResponse(branch.name(), branch.commit().sha())).toList();
            return new RepositoryResponse(repositoryName, login, branchResponse);
        }).toList();
    }
}
