package pl.rekru.github_proxy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

@ImportHttpServices(group = "github", types = GithubClient.class)
@SpringBootApplication
public class GithubProxyApplication {


	public static void main(String[] args) {
		SpringApplication.run(GithubProxyApplication.class, args);
	}

	@Bean
    RestClientHttpServiceGroupConfigurer githubGroupConfigurer(
			@Value("${github.api.base-url}") String baseUrl) {
		return groups -> groups.filterByName("github")
				.forEachClient((group, builder) -> builder.baseUrl(baseUrl));
	}

}
