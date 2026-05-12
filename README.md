# Solidar IO - Projeto ajustado para atividade de Testes Automatizados

Este pacote contém:

- `original-app/`: código-fonte original do aplicativo Android Solidar IO, sem arquivos locais de build.
- `api-tests/`: projeto Java/Maven com testes automatizados de API usando BDD, Gherkin, Cucumber, Rest Assured e JSON Schema.
- `.github/workflows/api-tests.yml`: pipeline GitHub Actions para executar os testes sem instalação local.
- `documentacao/`: roteiro para montar as evidências da entrega.

## Observação importante

O projeto enviado é um aplicativo Android em Kotlin/Jetpack Compose. Ele não possui uma API/backend real dentro do ZIP. Para atender ao requisito da atividade sem instalar nada no computador, foi criado um projeto de testes de API com uma API mockada em memória durante a execução dos testes.

Essa estrutura permite demonstrar:

- cenários BDD em Gherkin;
- validação de status code;
- validação do corpo JSON;
- validação de contrato com JSON Schema;
- execução em pipeline CI/CD pelo GitHub Actions.

## Como executar sem instalar nada no computador

1. Crie um repositório no GitHub.
2. Faça upload de todos os arquivos deste pacote no repositório.
3. Acesse a aba **Actions** do repositório.
4. Abra o workflow **API Tests - Solidar IO**.
5. Clique em **Run workflow**.
6. Aguarde a execução finalizar.
7. Tire prints da execução com sucesso e do relatório publicado como artefato.

## Como executar no Codespaces, se necessário

1. Abra o repositório no GitHub.
2. Clique em **Code** > **Codespaces** > **Create codespace on main**.
3. No terminal do Codespaces, execute:

```bash
cd api-tests
mvn clean test
```

O relatório HTML será gerado em:

```text
api-tests/target/cucumber-report.html
```

## APIs cobertas nos testes

- Centros de doação:
  - `GET /api/centers`
  - `GET /api/centers/lar-sao-francisco`
  - cenário negativo para centro inexistente

- Doações:
  - `POST /api/donations`
  - cenário negativo para doação inválida
  - `GET /api/donations/user/1`

- Transportes:
  - `POST /api/transports`
  - cenário negativo para transporte inválido
  - `GET /api/transports/active`

## Evidências para a entrega

Use o arquivo `documentacao/roteiro-evidencias.md` como base para montar o PDF/PPT solicitado pela atividade.
