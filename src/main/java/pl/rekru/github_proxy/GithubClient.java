package pl.rekru.github_proxy;


import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange(accept = "application/vnd.github.v3+json")
interface GithubClient {

    @GetExchange("/users/{user}/repos")
    List<GithubRepo> getRepos(@PathVariable String user);

    @GetExchange("/repos/{owner}/{repo}/branches")
    List<GithubBranch> getRepoBranches(@PathVariable String owner,
                                             @PathVariable String repo);
}
