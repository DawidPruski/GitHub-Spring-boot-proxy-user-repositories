package com.dawidpruski.github_proxy;

public record GithubBranchDTO(String name, Commit commit) {
    public record Commit(String sha) {
    }
}
