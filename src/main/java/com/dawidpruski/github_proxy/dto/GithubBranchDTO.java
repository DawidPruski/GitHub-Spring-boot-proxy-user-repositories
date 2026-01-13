package com.dawidpruski.github_proxy.dto;

public record GithubBranchDTO(String name, Commit commit) {
    public record Commit(String sha) {
    }
}
