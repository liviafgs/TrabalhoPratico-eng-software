
# Front-end — Conexão Solidária

## 1. Descrição

O front-end da Conexão Solidária é responsável pela interface de interação entre os estabelecimentos doadores e as instituições beneficiárias.

A aplicação permite que os usuários realizem cadastros, consultem ofertas de alimentos, registrem demandas, solicitem doações e acompanhem o andamento das solicitações.

A interface foi desenvolvida para facilitar a conexão entre estabelecimentos que possuem alimentos excedentes e instituições que necessitam desses alimentos.

## 2. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| HTML5 | Estruturação das páginas e formulários da aplicação. |
| CSS3 | Estilização, organização visual e responsividade da interface. |
| JavaScript | Implementação das interações e funcionalidades da aplicação. |
| Fetch API | Comunicação HTTP entre o front-end e o backend. |
| LocalStorage | Armazenamento do token de autenticação no navegador. |

## 3. Estrutura de arquivos

O diretório `front-end/` está organizado da seguinte forma:

```text
front-end/
├── index.html
├── style.css
├── app.js
└── script.js
```

| Arquivo | Descrição |
|---|---|
| `index.html` | Documento principal da interface. Contém as telas, formulários, menus e elementos da aplicação. |
| `style.css` | Define a identidade visual, cores, espaçamentos, componentes e estilos da interface. |
| `app.js` | Implementa a integração com a API, autenticação, carregamento de dados e operações da aplicação. |
| `script.js` | Contém uma implementação anterior do protótipo com dados locais, mantida no diretório. |

## 4. Funcionalidades da interface

A aplicação disponibiliza funcionalidades diferentes conforme o perfil do usuário.

### 4.1. Autenticação e cadastro

- Login com e-mail e senha.
- Cadastro de usuários.
- Seleção entre estabelecimento doador e instituição beneficiária.
- Cadastro dos dados da organização.
- Encerramento de sessão.

### 4.2. Funcionalidades dos estabelecimentos doadores

- Cadastro de ofertas de alimentos.
- Consulta das demandas das instituições.
- Visualização das solicitações recebidas.
- Aceitação e recusa de solicitações.
- Agendamento de retiradas.
- Confirmação da retirada dos alimentos.

### 4.3. Funcionalidades das instituições beneficiárias

- Consulta de ofertas disponíveis.
- Filtragem de ofertas por alimento, quantidade e data.
- Solicitação de alimentos.
- Cadastro de demandas.
- Definição de prioridade e finalidade das demandas.
- Consulta e acompanhamento das solicitações.
- Cadastro do perfil de atendimento.
- Cadastro de nutricionista responsável.

### 4.4. Funcionalidades compartilhadas

- Visualização de informações do perfil.
- Consulta de notificações.
- Marcação de notificações como lidas.
- Atualização dos dados apresentados na interface.

## 5. Comunicação com o backend

A comunicação entre o front-end e o backend é realizada por meio de requisições HTTP utilizando a Fetch API.

O arquivo `app.js` centraliza as chamadas à API, realiza o tratamento das respostas e utiliza o token de autenticação no cabeçalho das requisições protegidas.

A aplicação utiliza como endereço padrão da API:

```text
https://trabalhopratico-eng-software.onrender.com
```

Para execução local, também é possível informar outro endereço da API por meio do parâmetro `apiBase` na URL.

Exemplo:

```text
http://localhost:5500/?apiBase=http://localhost:8080
```

## 6. Pré-requisitos

Para executar o front-end, são necessários:

- Navegador atualizado;
- Python 3 ou outra ferramenta para disponibilizar arquivos por um servidor HTTP local;
- Backend da aplicação em execução para utilizar as funcionalidades que dependem da API.

Não é necessário instalar dependências JavaScript adicionais para executar a interface.

## 7. Instalação e execução

### 7.1. Obter o projeto

Clone o repositório:

```bash
git clone https://github.com/liviafgs/TrabalhoPratico-eng-software.git
```

Acesse o diretório do front-end:

```bash
cd TrabalhoPratico-eng-software/front-end
```

### 7.2. Iniciar o servidor local

Execute:

```bash
python3 -m http.server 5500
```

### 7.3. Acessar a aplicação

Abra o navegador e acesse:

```text
http://localhost:5500
```

A interface utilizará o endereço padrão da API configurado no `app.js`.

Caso seja necessário utilizar um backend local, informe o endereço por meio do parâmetro `apiBase`.

## 8. Observações

- O arquivo `index.html` carrega o `style.css` e o `app.js`.
- O `app.js` contém a implementação utilizada atualmente para comunicação com o backend.
- O `script.js` mantém uma versão anterior do protótipo, baseada em dados locais.
- As funcionalidades que dependem de persistência e processamento de dados necessitam de comunicação com o backend.
- As configurações de acesso à API estão centralizadas no arquivo `app.js`.
