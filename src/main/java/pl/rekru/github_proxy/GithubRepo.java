package pl.rekru.github_proxy;

record GithubRepo(String name, boolean fork, Owner owner) {
    record Owner(String login) {
    }
}
