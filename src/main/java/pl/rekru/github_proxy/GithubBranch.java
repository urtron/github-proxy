package pl.rekru.github_proxy;

record GithubBranch(String name, Commit commit) {

    record Commit(String sha) {
    }
}
