# Conexão Solidária — Guia do repositório

### Identificação do projeto

| Campo | Informação |
|---|---|
| Nome do projeto | Conexão Solidária |
| Repositório | https://github.com/liviafgs/TrabalhoPratico-eng-software |
| Disciplina/turma | Engenharia de Software — 2026/2 |
| Professor | Prof. Johnatan Oliveira |
| Problema escolhido | Dificuldade na destinação de alimentos excedentes de comércios para instituições de caridade |
| Público principal | Estabelecimentos doadores e instituições beneficentes |
| Proposta | Aplicação web para conectar comércios que possuem alimentos excedentes a instituições que podem recebê-los |
| Aplicação publicada | O README registra o link como em andamento; não há URL pública confirmada no material consultado |
| Vídeo final | O README registra o link como em andamento |

### Integrantes

| Integrante | Usuário no GitHub | Responsabilidade principal registrada |
|---|---|---|
| Letícia Cristhinie Alexandre | @Letícia-Cristhinie | Front-end |
| Lívia Fagundes dos Santos | @liviafgs | Front-end e documentação |
| Raíssa Fernandes | @raissafernandesdesouza | Back-end e documentação |

O README atual lista esses três integrantes. Documentos e registros anteriores também mencionam Rawany Medonça em atividades iniciais; a documentação registra sua participação inicial no back-end e o encerramento de sua participação antes da conclusão.

### Organização do repositório

| Caminho | Conteúdo/finalidade |
|---|---|
| `README.md` | Identificação do projeto, resumo da solução e instruções de execução do back-end |
| `BackEnd/` | Código-fonte Java do servidor e dos serviços da aplicação |
| `front-end/` | Interface web em HTML, CSS e JavaScript |
| `docs/` | Documentação de requisitos, arquitetura, decisões, testes, sprints e reuniões |
| `docs/sprints/` | Registros das Sprints 1 a 8 |
| `docs/requisitos/` | Documento de requisitos |
| `docs/arquitetura/` | Documento de arquitetura |
| `docs/testes/` | Plano e registros de testes |
| `docs/padroes/` | Documentação de padrões de projeto |
| `docs/projeto/` | Decisões e guia de desenvolvimento |
| `modelaem/` | Modelagem do sistema |

### Visão geral das oito sprints

| Sprint | Tema registrado | Resultado/documentação identificada |
|---|---|---|
| Sprint 1 | Problema, visão do produto e organização inicial | Problema e público-alvo delimitados; proposta do Conexão Solidária definida; repositório, documentos iniciais, backlog e GitHub Project organizados |
| Sprint 2 | Requisitos e escopo validável da solução | Documento com quatro perfis de usuários, 23 requisitos funcionais, 11 requisitos não funcionais, 13 regras de negócio e seis histórias de usuário com critérios de aceitação |
| Sprint 3 | Modelagem do sistema | Modelagem comportamental e estrutural versionada em `modelaem/modelagem.md`, com relação entre requisitos, modelos e código |
| Sprint 4 | Padrões de projeto e evolução do código | Documentação de padrões e decisões de refatoração, incluindo centralização de disponibilidade e autorização |
| Sprint 5 | Evolução e integração da aplicação | Registros da evolução do código e integração das partes da aplicação; consultar o arquivo específico da sprint para o detalhamento das entregas |
| Sprint 6 | Arquitetura e organização | Documento `docs/arquitetura/arquitetura.md`, com visão geral, diagramas, componentes, responsabilidades, tecnologias, decisões, requisitos não funcionais, implantação, riscos e correspondência com o código |
| Sprint 7 | Planejamento e execução inicial dos testes | Plano de testes e registro histórico de 66 testes automatizados aprovados; testes manuais realizados com API simulada; PostgreSQL permaneceu pendente de validação |
| Sprint 8 | Validação final e situação do produto | Consolidação documental do estado do produto, matriz preliminar de requisitos e limitações; nova execução dos testes e validação integrada com PostgreSQL não estão comprovadas no documento |

### Documentos de sprint

- [Sprint 1](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-01.md)
- [Sprint 2](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-02.md)
- [Sprint 3](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-03.md)
- [Sprint 4](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-04.md)
- [Sprint 5](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-05.md)
- [Sprint 6](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-06.md)
- [Sprint 7](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-07.md)
- [Sprint 8](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/sprints/sprint-08.md)

### Funcionalidades previstas e registradas

O escopo documentado contempla:

- cadastro de estabelecimentos doadores e instituições beneficiárias;
- autenticação e controle de acesso por perfil;
- cadastro e publicação de ofertas de alimentos;
- consulta e filtragem de ofertas;
- solicitação de alimentos pelas instituições;
- controle da quantidade disponível e prevenção de solicitações acima do estoque;
- acompanhamento dos estados das solicitações;
- confirmação de retirada;
- cadastro e consulta de demandas;
- definição de prioridade das demandas;
- cálculo de quantidade de referência com base em beneficiários e consumo per capita;
- alerta para demandas acima da referência e registro de justificativa para situações excepcionais;
- histórico de doações;
- notificações;
- compatibilidade entre ofertas e demandas.

A existência de uma funcionalidade no escopo, na interface ou no código não significa, por si só, que ela foi validada ponta a ponta.

### Tecnologias identificadas no repositório

| Camada/uso | Tecnologia ou recurso |
|---|---|
| Front-end | HTML5, CSS3 e JavaScript |
| Comunicação front-end/back-end | Fetch API e HTTP |
| Back-end | Java 17 |
| Servidor HTTP | `com.sun.net.httpserver.HttpServer` |
| Persistência configurada | PostgreSQL por JDBC |
| Migrações | Liquibase 4.29.2 |
| Testes automatizados | JUnit 5.10.2 |
| Build | Maven |
| Autenticação | Token Bearer e armazenamento do token no `localStorage` do front-end |

### Organização interna identificada

O back-end utiliza pacotes/camadas para `server`, `controller`, `service`, `repository`, `model`, `security`, `dto`, `exception` e `config`. A composição de dependências é realizada em `ApplicationConfig`.

O front-end possui os arquivos principais `index.html`, `style.css`, `app.js` e `script.js`. O `app.js` contém a integração HTTP com a API; o `script.js` mantém uma implementação anterior baseada em dados locais. O `app.js` contém a integração HTTP com a API, enquanto `script.js` mantém uma implementação anterior baseada em dados locais.

### Arquitetura e decisões registradas

A arquitetura documentada é monolítica, com front-end estático e back-end Java. O servidor HTTP é iniciado na porta 8080. As decisões arquiteturais identificadas incluem:

- `DA-01`: organização do back-end em camadas;
- `DA-02`: composição manual das dependências;
- `DA-03`: servidor HTTP nativo e aplicação monolítica;
- `DA-04`: persistência PostgreSQL com JDBC e Liquibase, utilizando `backend_entity_store`;
- `DA-05`: front-end estático com integração HTTP.

As decisões e refatorações documentadas também incluem:

- `DP-01`: centralização da regra de disponibilidade em `DisponibilidadeOfertaService`;
- `DP-02`: centralização da autorização por propriedade em `AccessControl`;
- `DP-03`: migração planejada das verificações de permissão dos controllers para os serviços.

**Observação sobre persistência:** a implementação consultada utiliza uma tabela de armazenamento genérico `backend_entity_store`, com os objetos serializados em `payload`, identificados por `entity_type` e `entity_key`. Os dados das entidades são armazenados nessa estrutura genérica, e não em tabelas relacionais próprias para cada entidade.

### Padrões de projeto documentados

O documento `docs/padroes/padroes-de-projeto.md` registra a aplicação/avaliação de padrões e soluções de organização, incluindo Facade, centralização de autorização e centralização da disponibilidade. O documento também discute alternativas que não foram consideradas necessárias, como Strategy, Factory Method, Observer e Singleton. 

### Documentos principais do projeto

| Documento | Finalidade |
|---|---|
| [README.md](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/README.md) | Identificação, resumo e execução do projeto |
| [Requisitos](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/requisitos/requisitos.md) | Atores, requisitos, regras de negócio, histórias, critérios e escopo |
| [Arquitetura](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/arquitetura/arquitetura.md) | Componentes, responsabilidades, tecnologias e decisões arquiteturais |
| [Modelagem](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/modelaem/modelagem.md) | Modelos comportamentais e estruturais |
| [Decisões de projeto](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/projeto/decisoes-de-projeto.md) | Decisões técnicas do projeto |
| [Guia de desenvolvimento](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/projeto/guia-de-desenvolvimento.md) | Convenções e fluxo de desenvolvimento |
| [Padrões de projeto](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/padroes/padroes-de-projeto.md) | Padrões aplicados e justificativas |
| [Plano de testes](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/testes/plano-de-testes.md) | Estratégia, casos, critérios e resultados de teste |
| [Matriz de rastreabilidade](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/rastreabilidade.md) | Relação entre requisitos, artefatos, código e testes |
| [Registro de uso de IA](https://github.com/liviafgs/TrabalhoPratico-eng-software/blob/main/docs/uso-de-ia.md) | Transparência sobre uso de ferramentas de IA |

## Situação de testes e validação

A Sprint 7 registra historicamente a execução de 66 testes automatizados no back-end, com 66 aprovados, zero falhas, zero erros e zero ignorados. O comando documentado é:

```bash
mvn -f BackEnd/pom.xml test
```

As classes de teste identificadas incluem:

1. `CadastroBasicoServiceTest`;
2. `DemandaCoerenciaServiceTest`;
3. `DemandaConsultaServiceTest`;
4. `HistoricoDoacaoServiceTest`;
5. `NotificacaoServiceTest`;
6. `OfertaDisponibilidadeServiceTest`;
7. `OportunidadeServiceTest`;
8. `RequisitosNovosServiceTest`;
9. `SolicitacaoStatusServiceTest`.

A Sprint 7 também registra testes manuais da interface com API simulada. A integração completa com PostgreSQL permaneceu pendente naquele registro.

**Situação documentada na Sprint 8:** o arquivo não comprova uma nova execução dos 66 testes. O resultado de 66 aprovados é histórico da Sprint 7 (13/11/2026), não resultado de uma nova execução na Sprint 8. Também não há comprovação documental de um fluxo ponta a ponta com front-end, back-end e PostgreSQL reais.

A matriz da Sprint 8 classifica diversos requisitos como parcialmente validados, não validados ou pendentes de nova evidência. Desempenho, acessibilidade, responsividade e compatibilidade entre navegadores não possuem validação formal comprovada no material consultado.

## Execução do projeto

O README informa que o back-end requer Java 17, Maven e PostgreSQL. O Liquibase aplica as migrações durante a inicialização. Configure as variáveis de ambiente antes de iniciar:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/conexao_solidaria
export DB_USERNAME=conexao_solidaria
export DB_PASSWORD='sua-senha-do-postgres'
mvn -f BackEnd/pom.xml clean compile exec:java
```

`DB_URL`, `DB_USERNAME` e `DB_PASSWORD` substituem os valores padrão de `BackEnd/src/main/resources/application.properties`. O servidor HTTP inicia na porta 8080 somente após conectar ao banco e executar as migrações.

Para executar os testes automatizados:

```bash
mvn -f BackEnd/pom.xml test
```

O front-end está no diretório `front-end`. O arquivo `index.html` carrega a interface, e o `app.js` contém a implementação de comunicação com a API.

## Histórico do GitHub e evidências

Links de consulta:

- [Issues](https://github.com/liviafgs/TrabalhoPratico-eng-software/issues)
- [Pull Requests](https://github.com/liviafgs/TrabalhoPratico-eng-software/pulls)
- [Commits da branch main](https://github.com/liviafgs/TrabalhoPratico-eng-software/commits/main/)
- [Tags](https://github.com/liviafgs/TrabalhoPratico-eng-software/tags)
- [GitHub Project registrado nas sprints iniciais](https://github.com/users/liviafgs/projects/3)

Pull Requests incorporados ao repositório:

| PR | Título no GitHub | Autor | Incorporação | Arquivos e alterações | Descrição das contribuições |
|---|---|---|---|---|---|
| [#79](https://github.com/liviafgs/TrabalhoPratico-eng-software/pull/79) | `sprint-6-documento-arquitetura` | `raissafernandesdesouza` | 07/11/2026 | `docs/arquitetura/arquitetura.md` — criação/atualização de 169 linhas. | Inclusão do documento de arquitetura da Sprint 6, com visão geral da solução, diagrama de contexto, diagrama de componentes, responsabilidades dos componentes, decisões arquiteturais, implantação, riscos e correspondência entre arquitetura e código. A versão registrada nesse PR descrevia a situação técnica existente naquele momento, incluindo repositórios em memória e integração do front-end ainda não identificada. |
| [#86](https://github.com/liviafgs/TrabalhoPratico-eng-software/pull/86) | `Fix/arrumando back` | `raissafernandesdesouza` | 16/11/2026 | 41 arquivos; 1.824 adições e 138 remoções. Entre os arquivos centrais: `BackEnd/pom.xml`, `ApplicationConfig.java`, controllers de nutricionista e perfil de atendimento, modelos, repositórios, `DatabaseStore.java` e `PersistentConcurrentMap.java`. | Integração dos módulos do back-end e ajustes estruturais. Foram adicionadas as dependências PostgreSQL JDBC 42.7.4 e Liquibase 4.29.2; criado `DatabaseStore` para configuração de conexão e migrações; alterada a composição da aplicação para inicializar o armazenamento e injetá-lo nos repositórios; adaptados os repositórios para persistência; ajustados modelos e endpoints, incluindo consultas do nutricionista e do perfil de atendimento do usuário autenticado. A descrição do PR também informa a inclusão de relatório de testes para revisão. |
| [#89](https://github.com/liviafgs/TrabalhoPratico-eng-software/pull/89) | `ajustes e sprint 8` | `Leticia-Cristhinie` | 23/11/2026 | `docs/arquitetura/arquitetura.md`, `docs/sprints/sprint-07.md`, `docs/sprints/sprint-08.md` e `docs/testes/plano-de-testes.md` — 4 arquivos, 236 adições e 16 remoções. | Atualização da documentação arquitetural para refletir a implementação de persistência PostgreSQL/JDBC/Liquibase e a existência de chamadas HTTP no `front-end/app.js`; inclusão do registro da Sprint 8; atualização do registro da Sprint 7; ampliação do plano de testes com cenários, resultados e situação de validação. |
| [#90](https://github.com/liviafgs/TrabalhoPratico-eng-software/pull/90) | `Adiciona registro de uso de IA no projeto` | `raissafernandesdesouza` | 29/11/2026 | `docs/uso-de-ia.md` — criação de 40 linhas. | Inclusão do registro de uso de Inteligência Artificial pela equipe ao longo das sprints, com ferramentas utilizadas, finalidades e atividades apoiadas por IA, além do registro de revisão humana do conteúdo e das implementações. |
| [#91](https://github.com/liviafgs/TrabalhoPratico-eng-software/pull/91) | `Create traceability matrix documentation` | `raissafernandesdesouza` | 29/11/2026 | `docs/rastreabilidade.md` — criação de 51 linhas. | Inclusão da matriz de rastreabilidade relacionando requisitos funcionais e não funcionais a histórias/Issues, modelos, decisões e padrões, arquivos de código, casos de teste, resultados/evidências e situação final. A matriz registra os requisitos RF-01 a RF-23 e RNF-01 a RNF-11. |
| [#92](https://github.com/liviafgs/TrabalhoPratico-eng-software/pull/92) | `add readme src` | `raissafernandesdesouza` | 29/11/2026 | `BackEnd/src/README.md` — criação de 152 linhas. | Inclusão de documentação descritiva da interface web: tecnologias HTML5, CSS3, JavaScript, Fetch API e LocalStorage; estrutura de arquivos; funcionalidades por perfil; comunicação com a API; endereço padrão informado para a API; pré-requisitos e instruções para execução local. O conteúdo do arquivo é intitulado “Front-end — Conexão Solidária”, embora o caminho criado no repositório seja `BackEnd/src/README.md`. |
| [#93](https://github.com/liviafgs/TrabalhoPratico-eng-software/pull/93) | `Add contribution guidelines for project members` | `raissafernandesdesouza` | 29/11/2026 | `docs/CONTRIBUINDO.md` — criação de 49 linhas. | Inclusão do registro de participação individual, com as atividades atribuídas a Raíssa Fernandes, Letícia Cristhinie Alexandre, Lívia Fagundes dos Santos e Rawany Medonça. O documento descreve contribuições em back-end, front-end, integração, documentação e publicação, além de contextualizar o encerramento da participação de Rawany antes da conclusão do projeto. |

Todos os sete PRs listados aparecem como fechados e incorporados (`merged`) à branch `main` no histórico consultado. Os detalhes acima descrevem os arquivos e alterações registrados pelo GitHub; a incorporação de um PR, isoladamente, não representa comprovação de que todos os fluxos do sistema foram executados em ambiente integrado.

O histórico também contém um commit de 27/11/2026, `39dfa854d6523f835db89cdeaaff99b6c03f9ee7`, com a mensagem `bd: conecta ao banco de dados real`. Ele adiciona a implementação `DatabaseStore`, configuração JDBC/Liquibase e persistência dos repositórios. A presença do commit comprova a alteração no código, mas não comprova que a conexão e os testes integrados tenham sido executados e aprovados.
