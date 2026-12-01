# Trabalho Final de Engenharia de Software — Conexão Solidária

## 1. Identificação do projeto

| Campo | Informação |
|---|---|
| Nome do projeto | Conexão Solidária — Destinando excedentes alimentares à doação |
| Problema escolhido | Dificuldade na destinação de alimentos excedentes de comércios para instituições de caridade |
| Turma/semestre | Engenharia de Software — 2026/2 |
| Professor | Prof. Johnatan Oliveira |
| Link do GitHub | https://github.com/liviafgs/TrabalhoPratico-eng-software |
| Link do GitHub Project | https://github.com/users/liviafgs/projects/3 |
| Link da aplicação publicada | https://trabalho-pratico-eng-software.vercel.app/ |
| Link do vídeo final | https://youtu.be/fZmp-fqvwFU?is=8WnA_zEiTBZhvkmk |

### Integrantes

| Nome completo | Usuário no GitHub | Responsabilidade principal | Outras contribuições |
|---|---|---|---|
| Letícia Cristhinie Alexandre | @Letícia-Cristhinie | Desenvolvimento do front-end | Ajustes na interface e documentação das sprints |
| Lívia Fagundes dos Santos | @liviafgs | Scrum Master | Desenvolvimento do front-end, documentação e organização do projeto |
| Raíssa Fernandes | @raissafernandesdesouza | Desenvolvimento do back-end | Arquitetura, persistência de dados, documentação, rastreabilidade e registro de uso de IA |

## 2. Resumo da solução

**Problema:**

Comércios como supermercados, restaurantes e padarias podem possuir alimentos excedentes que ainda estão próprios para consumo, mas que não serão comercializados. Ao mesmo tempo, instituições de caridade precisam de alimentos para atender pessoas em situação de vulnerabilidade social. A falta de uma forma organizada de conectar esses dois públicos dificulta a realização de doações e pode contribuir para o desperdício de alimentos que ainda poderiam ser aproveitados.

**Solução proposta:**

O Conexão Solidária é uma aplicação web desenvolvida para conectar estabelecimentos que possuem alimentos excedentes a instituições de caridade interessadas em recebê-los. Os estabelecimentos podem cadastrar ofertas de alimentos disponíveis, enquanto as instituições podem consultar essas ofertas, registrar demandas e solicitar doações. A plataforma busca organizar o processo de doação, facilitar a comunicação entre os envolvidos e contribuir para a redução do desperdício alimentar.

**Público principal:**

- Estabelecimentos comerciais, como supermercados, restaurantes, padarias e outros comércios que possuem alimentos excedentes.
- Instituições beneficentes que realizam ações de assistência social e distribuição de alimentos.
- Responsáveis pela administração e acompanhamento das doações.

**Funcionalidades prioritárias:**

- Cadastro e autenticação de estabelecimentos doadores e instituições beneficiárias.
- Cadastro, publicação, consulta e filtragem de ofertas de alimentos disponíveis para doação.
- Cadastro e consulta de demandas das instituições beneficiárias.
- Manifestação de interesse e solicitação de alimentos disponíveis.
- Controle da quantidade disponível, evitando solicitações superiores ao estoque informado.
- Acompanhamento do status das solicitações e confirmação de retirada.
- Histórico de doações e notificações relacionadas às movimentações.
- Compatibilidade entre ofertas disponíveis e demandas cadastradas pelas instituições.

## 3. Comece por aqui

Para conhecer e executar o projeto, recomenda-se seguir esta sequência:

1. Consulte este `README.md` para conhecer a proposta, os integrantes, as tecnologias e as instruções de execução.
2. Consulte o documento de [visão geral do projeto](docs/visao-geral.md).
3. Consulte o [documento de requisitos](docs/requisitos/requisitos.md) para conhecer os requisitos funcionais, não funcionais e regras de negócio.
4. Consulte a [modelagem do sistema](modelaem/modelagem.md) para compreender os modelos desenvolvidos.
5. Consulte o documento de [arquitetura](docs/arquitetura/arquitetura.md) para conhecer a organização técnica da aplicação.
6. Consulte os [padrões de projeto](docs/padroes/padroes-de-projeto.md) e as [decisões de projeto](docs/projeto/decisoes-de-projeto.md).
7. Consulte o [guia de desenvolvimento](docs/projeto/guia-de-desenvolvimento.md) para conhecer as convenções adotadas pela equipe.
8. Consulte o [plano de testes](docs/testes/plano-de-testes.md) e a [matriz de rastreabilidade](docs/rastreabilidade.md).
9. Consulte os registros das [Sprints 1 a 8](docs/sprints/).
10. Para executar o sistema, siga as instruções da seção 7 deste documento.

O repositório também contém o documento [CONTRIBUINDO.md](docs/CONTRIBUINDO.md), com orientações e registros relacionados à participação dos integrantes, e o [registro de uso de Inteligência Artificial](docs/uso-de-ia.md).

Os arquivos de sprint funcionam como registros e índices das entregas realizadas, permitindo consultar os documentos, decisões e implementações relacionados a cada etapa.

## 4. Cronograma e pontuação

O projeto foi desenvolvido ao longo de oito sprints, conforme o cronograma estabelecido para a disciplina.

| Etapa | Data | Entrega central | Pontos | Tag obrigatória |
|---|---|---|---:|---|
| Sprint 1 | 24/08/2026 | Problema, visão do produto, Scrum, GitHub e backlog inicial | 2,5 | `sprint-01` |
| Sprint 2 | 14/09/2026 | Requisitos verificáveis e escopo da aplicação | 2,5 | `sprint-02` |
| Sprint 3 | 28/09/2026 | Modelagem e rastreabilidade | 2,5 | `sprint-03` |
| Sprint 4 | 13/10/2026 | Princípios de projeto e decisões locais | 2,5 | `sprint-04` |
| Sprint 5 | 26/10/2026 | Padrões de projeto aplicados ao código | 2,5 | `sprint-05` |
| Sprint 6 | 09/11/2026 | Arquitetura global da aplicação | 2,5 | `sprint-06` |
| Sprint 7 | 16/11/2026 | Plano de testes e primeiras execuções | 2,5 | `sprint-07` |
| Sprint 8 | 23/11/2026 | Validação final e estabilização | 2,5 | `sprint-08` |
| Entrega final | 30/11/2026 | GitHub consolidado, slides e vídeo no YouTube | 5,0 | `versao-final` |
| **Total** | | | **25,0** | |

As versões correspondentes às sprints devem ser identificadas pelas respectivas tags no GitHub. A avaliação considera a versão registrada na tag de cada sprint.

## 5. Como cada sprint é avaliada

Cada sprint possui valor de 2,5 pontos, distribuídos entre quatro dimensões:

| Dimensão | Pontos | O que deve estar verificável |
|---|---:|---|
| Artefato central da disciplina | 0,75 | Documento específico da etapa, tecnicamente consistente e completo |
| Incremento da aplicação web | 0,75 | Código, protótipo, teste ou funcionalidade que demonstre evolução concreta |
| Scrum e gestão do trabalho | 0,50 | Issues, Sprint Backlog, responsáveis, critérios de aceitação e revisão |
| GitHub, documentação e rastreabilidade | 0,50 | Commits, links, tag, organização e relação entre artefatos e código |
| **Total** | **2,50** | |

O desenvolvimento do Conexão Solidária foi acompanhado por documentação das sprints, organização do repositório, evolução do código e registros das decisões técnicas.

A organização e o acompanhamento das atividades da equipe também contaram com a atuação de Lívia Fagundes dos Santos como Scrum Master.

Os documentos de cada sprint apresentam o desenvolvimento realizado e os artefatos relacionados à respectiva etapa.

## 6. Estrutura do repositório

A organização do repositório está dividida entre o código-fonte da aplicação e os documentos produzidos durante o desenvolvimento.

```text
TrabalhoPratico-eng-software/
│
├── README.md
├── Dockerfile
│
├── BackEnd/
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   └── conexaosolidaria/
│           │       ├── config/
│           │       ├── controller/
│           │       ├── dto/
│           │       ├── exception/
│           │       ├── model/
│           │       ├── repository/
│           │       ├── security/
│           │       ├── server/
│           │       └── service/
│           │
│           └── resources/
│
├── front-end/
│   ├── index.html
│   ├── style.css
│   ├── app.js
│   └── script.js
│
├── docs/
│   ├── CONTRIBUTING.md
│   ├── CONTRIBUINDO.md
│   ├── visao-geral.md
│   ├── rastreabilidade.md
│   ├── uso-de-ia.md
│   │
│   ├── requisitos/
│   │   └── requisitos.md
│   │
│   ├── arquitetura/
│   │   └── arquitetura.md
│   │
│   ├── projeto/
│   │   ├── decisoes-de-projeto.md
│   │   └── guia-de-desenvolvimento.md
│   │
│   ├── padroes/
│   │   └── padroes-de-projeto.md
│   │
│   ├── testes/
│   │   └── plano-de-testes.md
│   │
│   ├── reunioes/
│   │
│   └── sprints/
│       ├── sprint-01.md
│       ├── sprint-02.md
│       ├── sprint-03.md
│       ├── sprint-04.md
│       ├── sprint-05.md
│       ├── sprint-06.md
│       ├── sprint-07.md
│       └── sprint-08.md
│
├── slides/
│
└── modelaem/
    └── modelagem.md
```

### Organização do back-end

O back-end foi desenvolvido em Java e organizado em camadas, separando as responsabilidades da aplicação:

| Pacote | Responsabilidade |
|---|---|
| `config` | Configuração e composição dos componentes da aplicação |
| `controller` | Recebimento e tratamento das requisições HTTP |
| `dto` | Objetos utilizados na transferência de dados |
| `exception` | Tratamento de exceções |
| `model` | Representação das entidades e estruturas do domínio |
| `repository` | Acesso e persistência dos dados |
| `security` | Autenticação e controle de acesso |
| `server` | Inicialização e configuração do servidor HTTP |
| `service` | Implementação das regras de negócio |

A configuração e a composição das dependências são realizadas em `ApplicationConfig`.

### Organização do front-end

O front-end utiliza HTML, CSS e JavaScript:

| Arquivo | Responsabilidade |
|---|---|
| `index.html` | Estrutura da interface |
| `style.css` | Estilização e apresentação visual |
| `app.js` | Comunicação HTTP com a API e integração com o back-end |
| `script.js` | Implementação anterior baseada em dados locais |

## 7. Execução da aplicação

### Tecnologias e pré-requisitos

Para executar o projeto, são necessários:

- Java 17;
- Maven;
- PostgreSQL;
- Navegador web.

As principais tecnologias utilizadas são:

| Tecnologia | Finalidade |
|---|---|
| HTML5 | Estrutura da interface |
| CSS3 | Estilização da aplicação |
| JavaScript | Comportamento e integração do front-end |
| Fetch API | Comunicação HTTP com o back-end |
| Java 17 | Desenvolvimento do back-end |
| `HttpServer` | Servidor HTTP |
| PostgreSQL | Banco de dados |
| JDBC | Comunicação com o banco de dados |
| Liquibase 4.29.2 | Controle e execução de migrações do banco |
| Maven | Gerenciamento de dependências e build |
| JUnit 5.10.2 | Testes automatizados |

### Configuração do banco de dados

O back-end utiliza PostgreSQL para persistência dos dados. O banco deve estar disponível antes da inicialização do servidor.

Crie/configure o banco `conexao_solidaria` e disponibilize as credenciais de acesso por meio das variáveis de ambiente:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/conexao_solidaria
export DB_USERNAME=conexao_solidaria
export DB_PASSWORD='sua-senha-do-postgres'
```

As variáveis `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` substituem os valores padrão definidos em:

```text
BackEnd/src/main/resources/application.properties
```

### Executando o back-end

Na raiz do repositório, execute:

```bash
mvn -f BackEnd/pom.xml clean compile exec:java
```

Durante a inicialização, o Liquibase aplica as migrações necessárias e os repositórios são configurados para persistir os dados no PostgreSQL.

O servidor HTTP é iniciado na porta `8080`, após a conexão com o banco de dados e a execução das migrações.

### Executando os testes automatizados

Para executar os testes do back-end, utilize:

```bash
mvn -f BackEnd/pom.xml test
```

O projeto possui classes de testes relacionadas a cadastro, demandas, histórico de doações, notificações, disponibilidade de ofertas, oportunidades e solicitações.

### Acessando a aplicação

A aplicação possui uma versão publicada no Vercel:

[Conexão Solidária — Acessar aplicação](https://trabalho-pratico-eng-software.vercel.app/)

Para executar o back-end localmente, siga as instruções de configuração do PostgreSQL e inicialização descritas nesta seção.

## 8. Regra de ouro da rastreabilidade

O desenvolvimento do Conexão Solidária utiliza a rastreabilidade para relacionar os problemas identificados às funcionalidades implementadas e às respectivas evidências.

O fluxo de rastreabilidade adotado é:

```text
Problema
   ↓
Requisito
   ↓
Issue
   ↓
Sprint
   ↓
Modelo / Decisão de projeto
   ↓
Código
   ↓
Teste
   ↓
Evidência
```

A matriz central desse relacionamento está documentada em:

[`docs/rastreabilidade.md`](docs/rastreabilidade.md)

O documento relaciona os requisitos funcionais RF-01 a RF-23 e os requisitos não funcionais RNF-01 a RNF-11 com os artefatos e elementos correspondentes do projeto.

Essa organização permite acompanhar a evolução dos requisitos, identificar sua relação com as implementações e consultar os testes e registros associados.

## 9. Entrega final

A entrega final do Conexão Solidária está organizada para apresentar a aplicação desenvolvida, sua documentação e os registros das etapas realizadas durante a disciplina.

O repositório deve estar consolidado na tag `versao-final`, contendo:

- Código-fonte atualizado da aplicação.
- Instruções de instalação e execução.
- Documentação dos requisitos.
- Documentação da modelagem.
- Decisões de projeto e padrões aplicados.
- Documentação da arquitetura.
- Plano de testes e evidências disponíveis.
- Matriz de rastreabilidade.
- Registro de uso de Inteligência Artificial.
- Documentação das oito sprints.
- Slides utilizados na apresentação, dentro da pasta `slides/`.
- Link do vídeo final no YouTube, público ou não listado.

### Vídeo de apresentação

O vídeo final deverá possuir duração máxima de 10 minutos e contemplar:

1. Apresentação inicial da documentação e da organização do repositório.
2. Explicação breve do problema que motivou o desenvolvimento do Conexão Solidária.
3. Apresentação da solução proposta.
4. Demonstração das principais funcionalidades da aplicação.
5. Compartilhamento legível da tela com a execução do sistema.
6. Apresentação de pelo menos um integrante visível no vídeo.

Não é necessário que todos os integrantes apareçam na apresentação.

**Link do vídeo:** [`Vídeo no youtube.`](https://youtu.be/fZmp-fqvwFU?is=8WnA_zEiTBZhvkmk)

**Tag da entrega final:** `versao-final`

A versão final do repositório deverá representar o estado consolidado do projeto na data da entrega, com os documentos, códigos e evidências correspondentes.
