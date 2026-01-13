package com.dawidpruski.github_proxy.exception;

public record ApiError(int status, String message) {
}