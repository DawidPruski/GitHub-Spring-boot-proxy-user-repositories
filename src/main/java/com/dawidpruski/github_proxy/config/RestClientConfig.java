package com.dawidpruski.github_proxy.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import com.dawidpruski.github_proxy.client.GithubApiClient;

@Configuration
public class RestClientConfig {

    @Value("${github.url}")
    private String baseUrl;

    @Bean
    RestClient restClient() {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    @Bean
    GithubApiClient githubApiClient(final RestClient restClient) {
        final var adapter = RestClientAdapter.create(restClient);
        final var factory = HttpServiceProxyFactory.builderFor(adapter).build();
        return factory.createClient(GithubApiClient.class);
    }
}