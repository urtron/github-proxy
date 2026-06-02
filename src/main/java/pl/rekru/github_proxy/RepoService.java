package pl.rekru.github_proxy;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
final class RepoService {
    private final GithubClient client;

    RepoService(GithubClient client) {
        this.client = client;
    }

    List<Repo> getNonForkRepos(String user) {
        return client.getRepos(user).stream()
                .filter(repo -> !repo.fork())
                .map(repo -> new Repo(repo.name(), repo.owner().login(),
                        client.getRepoBranches(repo.owner().login(), repo.name()).stream()
                                .map(branch -> new Branch(branch.name(), branch.commit().sha())).toList()
                )).toList();
    }

}
