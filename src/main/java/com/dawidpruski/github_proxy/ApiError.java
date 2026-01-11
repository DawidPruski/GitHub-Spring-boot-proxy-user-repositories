package com.dawidpruski.github_proxy;

public record ApiError(int status, String message) {
}