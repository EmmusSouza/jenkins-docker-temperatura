# Roteiro dos slides (Google Slides)
Título: "Jenkins + Docker: pipeline com build e testes em containers isolados" — Autor(es): <seu nome / dupla>

1. Capa
2. Objetivo e visão geral (diagrama: GitHub -> Jenkins -> container build -> container test)
3. Estratégia anterior: tudo rodando direto no agente do Jenkins (JDK/Maven instalados na máquina). Problemas: dependência do ambiente, "na minha máquina funciona", etapas não isoladas.
4. Nova estratégia: um container por etapa; Jenkins só orquestra.
5. O projeto: Conversor.java (colar código)
6. Os testes: ConversorTest.java (colar código)
7. docker-compose.build.yml (colar) + explicar volumes, cache .m2, `--exit-code-from`
8. docker-compose.test.yml (colar)
9. Jenkinsfile (colar) e como cada stage chama um compose
10. Por que `--abort-on-container-exit --exit-code-from`: propaga a falha do container para o stage
11. Configuração do job no Jenkins (prints: Pipeline from SCM)
12. Cenário 1: tudo certo (prints + link do vídeo)
13. Cenário 2: erro de compilação (prints + link do vídeo)
14. Lições aprendidas / próximos passos (agent docker, imagens próprias, Jenkins em container)
15. Referências
