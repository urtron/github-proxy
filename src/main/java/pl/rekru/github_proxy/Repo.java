package pl.rekru.github_proxy;

import java.util.List;

record Repo(
        String repoName,
        String ownerLogin,
        List<Branch> branches
) {
}
