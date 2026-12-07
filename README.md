# Jenkins + Docker: build e testes em containers isolados

Projeto Java (Maven + JUnit 5) com dois métodos de conversão de temperatura (F→C e C→F).
O pipeline do Jenkins sobe **um container só para compilar** e **outro só para testar**,
cada um descrito em seu próprio `docker-compose`.

```
Checkout -> [container temperatura-build] mvn compile -> [container temperatura-test] mvn test
```

## Arquivos
| Arquivo | Função |
|---|---|
| `src/main/.../Conversor.java` | Os 2 métodos |
| `src/test/.../ConversorTest.java` | 3 testes (6 asserts) |
| `docker/docker-compose.build.yml` | Container da etapa de build |
| `docker/docker-compose.test.yml` | Container da etapa de teste |
| `Jenkinsfile` | Pipeline: Checkout, Build, Test |

## Pré-requisitos (máquina local)
1. Docker Desktop rodando (`docker compose version` deve funcionar).
2. Jenkins local (jenkins.war ou instalador) com os plugins **Git**, **Pipeline** e **JUnit**.
   O usuário do serviço do Jenkins precisa conseguir executar `docker`.
3. Repositório publicado no GitHub.

## Configuração
1. `git add . && git commit -m "pipeline" && git remote add origin <URL> && git push -u origin main`
2. Jenkins > Novo Item > **Pipeline** > "Pipeline script from SCM" > Git > URL do repo > branch `main` > Script Path `Jenkinsfile`.
3. Salve e rode **Build with Parameters**.

## Cenários (para o vídeo)
- **Cenário 1 (tudo certo):** `INJETAR_ERRO` desmarcado. Build verde, testes verdes.
- **Cenário 2 (deu ruim):** marque `INJETAR_ERRO`. O compose de build injeta um `.java` com erro de sintaxe,
  o `mvn compile` falha, o container sai com código ≠ 0, o stage Build fica vermelho e o stage de teste nem executa.

Dica para o vídeo: deixe `docker ps` / Docker Desktop visível ao lado para mostrar
`temperatura-build` e depois `temperatura-test` subindo e sumindo.

## Rodar sem Jenkins
```
docker compose -f docker/docker-compose.build.yml up --abort-on-container-exit --exit-code-from build
docker compose -f docker/docker-compose.test.yml  up --abort-on-container-exit --exit-code-from test
```
