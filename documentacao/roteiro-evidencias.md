# Roteiro de documentação e evidências - Atividade de Testes Automatizados

## 1. Contexto do projeto

O projeto Solidar IO tem como objetivo conectar doadores, centros de doação e fluxos de transporte para facilitar a destinação de itens a instituições sociais. O tema possui aderência a ESG porque apoia reaproveitamento de recursos, redução de resíduos, inclusão social e rastreabilidade das ações realizadas.

## 2. Estratégia de testes

Como o pacote original contém um aplicativo Android, mas não possui backend/API real, foi criada uma camada de API mock para viabilizar a execução dos testes automatizados de API. A API mock é iniciada automaticamente durante os testes com MockWebServer, sem necessidade de instalar servidor, banco de dados ou ferramenta externa no computador.

## 3. Ferramentas utilizadas

- Java 17
- Maven
- Cucumber
- Gherkin
- Rest Assured
- JSON Schema Validator
- MockWebServer
- GitHub Actions

## 4. Cenários BDD implementados

Foram criados mais de 3 cenários BDD, cobrindo caminhos felizes e negativos.

### Funcionalidade: Consulta de centros de doação

- Listar centros de doação ativos com sucesso.
- Consultar detalhes de um centro específico com sucesso.
- Consultar centro inexistente deve retornar erro controlado.

### Funcionalidade: Registro e consulta de doações

- Registrar uma doação válida com sucesso.
- Bloquear uma doação inválida sem itens.
- Consultar histórico de doações do usuário.

### Funcionalidade: Gestão de transportes de doações

- Criar uma solicitação de transporte válida.
- Impedir solicitação de transporte sem endereço de coleta.
- Consultar transportes ativos.

## 5. Validações implementadas

Os testes validam:

- Status code das respostas.
- Campos relevantes do corpo JSON.
- Contratos de resposta usando JSON Schema.

## 6. Execução dos testes

A execução principal deve ser realizada pelo GitHub Actions, sem instalação local.

Comando executado pelo pipeline:

```bash
cd api-tests
mvn clean test
```

## 7. Evidências recomendadas para prints

Inclua no PDF/PPT os seguintes prints:

1. Estrutura de pastas do repositório no GitHub.
2. Arquivos `.feature` com os cenários em Gherkin.
3. Classe `ApiSteps.java` com as validações de status, corpo e schema.
4. Pasta `schemas` com os contratos JSON Schema.
5. Arquivo `.github/workflows/api-tests.yml` mostrando a configuração do pipeline.
6. Execução do GitHub Actions com status verde/sucesso.
7. Log do step `Executar testes automatizados` mostrando `BUILD SUCCESS`.
8. Artefato `cucumber-report` gerado pelo workflow.

## 8. Conclusão sugerida

A implementação dos testes automatizados permitiu validar as principais funcionalidades associadas ao fluxo de centros de doação, doações e transportes. A abordagem com BDD facilitou a documentação do comportamento esperado da aplicação, enquanto os testes de API garantiram status code, corpo de resposta e contrato JSON. A execução em GitHub Actions também reforçou a qualidade do projeto por meio de integração contínua, sem necessidade de instalação local.
