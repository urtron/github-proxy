package pl.rekru.github_proxy;


import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.client.RestTestClient;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class RepositoryControllerIntegrationTest {

    @Autowired
    RestTestClient client;

    static WireMockServer wireMock = new WireMockServer(0);

    @BeforeAll
    static void startWireMock() {
        wireMock.start();
    }

    @AfterAll
    static void stopWireMock() {
        wireMock.stop();
    }

    @BeforeEach
    void resetWireMock() {
        wireMock.resetAll();
    }

    @DynamicPropertySource
    static void wireMockProperties(DynamicPropertyRegistry registry) {
        registry.add("github.api.base-url", () -> "http://localhost:" + wireMock.port());
    }

    @Test
    void returnsOnlyNonForkRepositoriesWithBranches() {
        wireMock.stubFor(get(urlEqualTo("/users/rekru/repos")).willReturn(okJson("""
                    [{"name":"repo1","fork":false,"owner":{"login":"rekru"}},
                     {"name":"forked","fork":true,"owner":{"login":"rekru"}}]
                """)));
        wireMock.stubFor(get(urlEqualTo("/repos/rekru/repo1/branches")).willReturn(okJson("""
                    [{"name":"main","commit":{"sha":"abc123"}}]
                """)));
        client.get().uri("/users/rekru/repos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(1)
                .jsonPath("$[0].repoName").isEqualTo("repo1")
                .jsonPath("$[0].ownerLogin").isEqualTo("rekru")
                .jsonPath("$[0].branches[0].name").isEqualTo("main")
                .jsonPath("$[0].branches[0].lastCommitSha").isEqualTo("abc123");
    }

    @Test
    void returns404WhenGitHubUserNotFound() {
        wireMock.stubFor(get(urlEqualTo("/users/nonexistent/repos"))
                .willReturn(aResponse().withStatus(404)));

        client.get().uri("/users/nonexistent/repos")
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.status").isEqualTo(404)
                .jsonPath("$.message").isEqualTo("User not found");
    }

}
