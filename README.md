# GitHub Proxy

Proxy nad GitHub REST API. Listuje publiczne, nie-forkowe repozytoria
użytkownika wraz z gałęziami (nazwa + SHA ostatniego commita).

## Wymagania
- JDK 25

## Uruchomienie
```bash
./gradlew bootRun
```
Aplikacja startuje na porcie 8080.

## Endpoint
`GET /users/{username}/repos`

Przykład:
```bash
curl http://localhost:8080/users/{username}/repos
```

Przykładowa odpowiedź:
```json
[
  {
    "repoName": "todo-backend",
    "ownerLogin": "urtron",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "875147a007ea5d0e4d3eed56ad681fed7094d6ca"
      }
    ]
  },
  {
    "repoName": "todo-frontend",
    "ownerLogin": "urtron",
    "branches": [
      {
        "name": "master",
        "lastCommitSha": "2260fbe2a4138b5ccbdf2b1534ae28c334b6f5ec"
      }
    ]
  },
  {
    "repoName": "urtron",
    "ownerLogin": "urtron",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "6aaabbcb2a1f1e22fa0b9163252de7760aa62d53"
      }
    ]
  }
]
```

Gdy użytkownik nie istnieje — odpowiedź 404:
```json
{ "status": 404, "message": "User not found" }
```

## Testy
```bash
./gradlew test
```

## Ograniczenia
- Paginacja świadomie nieobsłużona zgodnie z założeniami — zwracana jest
  pierwsza strona odpowiedzi GitHuba.
