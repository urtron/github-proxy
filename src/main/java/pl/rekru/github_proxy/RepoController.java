package pl.rekru.github_proxy;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
final class RepoController {
    private final RepoService service;

    RepoController(RepoService service) {
        this.service = service;
    }

    @GetMapping("/users/{user}/repos")
    List<Repo> getRepos(@PathVariable String user) {
        return service.getNonForkRepos(user);
    }
}
