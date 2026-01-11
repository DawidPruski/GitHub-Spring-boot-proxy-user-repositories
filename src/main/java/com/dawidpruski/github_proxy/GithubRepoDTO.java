package com.dawidpruski.github_proxy;

public record GithubRepoDTO(String name, Boolean fork, Owner owner) {
    public record Owner(String login) {
    }
}
