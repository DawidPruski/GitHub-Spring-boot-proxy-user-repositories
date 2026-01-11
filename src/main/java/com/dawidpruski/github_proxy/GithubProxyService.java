package com.dawidpruski.github_proxy;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GithubProxyService {

    private final GithubProxyClient githubProxyClient;

    public GithubProxyService(GithubProxyClient githubProxyClient) {
        this.githubProxyClient = githubProxyClient;
    }

    public List<RepositoryResponse> getRepositoryNameOwnerBranches(String username) {

        List<GithubRepoDTO> gitHubResponse = githubProxyClient.getUserRepositories(username);

        return gitHubResponse.stream().filter(repo -> Boolean.FALSE.equals(repo.fork())).map(repo -> {
            String repositoryName = repo.name();
            String login = repo.owner().login();
            List<GithubBranchDTO> branches = githubProxyClient.getRepositoryBranches(login, repositoryName);
            List<BranchResponse> branchResponse = branches.stream().map(branch -> {
                String branchName = branch.name();
                String lastCommitSha = branch.commit().sha();
                return new BranchResponse(branchName, lastCommitSha);
            }).toList();
            return new RepositoryResponse(repositoryName, login, branchResponse);
        }).toList();
    }
}
