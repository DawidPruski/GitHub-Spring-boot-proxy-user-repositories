# GitHub Spring boot proxy user repository

## Overview

This proxy is written in Java and uses Spring Boot MVC architecture allowing the user to quickly retrieve information about a user's repositories and their branches, excluding forks.

![Proxy output on endpoint](images/Proxy_output_on_endpoint.png)

### Assumptions

The goal of this task was to build an application with:

- No pagination
- No security/authentication and no caching
- Minimal model classes
- All classes in the same package
- No WebFlux

### How it works

Below is a diagram representing the data flow of the application:

![Diagram](images/diagram.png)

### Stack

- Java 25
- Spring Boot 4.0

### Configuration

Default configuration is in [`src/main/resources/application.properties`](src/main/resources/application.properties):

- `server.port=8888`
- `github.url=https://api.github.com`

### Run locally

```sh
./mvnw spring-boot:run
```

Application starts on: `http://localhost:8888`

### API

#### `GET /{username}`

The application exposes an endpoint that returns all repositories that are not forks, including branch names and the last commit SHA, in the following format:

```json
    {
        "repositoryName": "Backpack_Brawl_AD_Watcher",
        "login": "DawidPruski",
        "branches": [
        {
            "name": "main",
            "lastCommitSha": "f68d4a0acb8243ac4b21ef652009a1f859b4390f"
        }
        ]
    },
```

### Tests

Tests are in
[`src/test/java/com/dawidpruski/github_proxy/GithubProxyApplicationTests.java`](src/test/java/com/dawidpruski/github_proxy/GithubProxyApplicationTests.java)
and use WireMock (port `8081`).
