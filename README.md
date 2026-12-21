# 🎓 Academic Platform API

API REST desenvolvida com **Java e Spring Boot** para gerenciamento de uma plataforma acadêmica, centralizando informações sobre turmas, matérias, professores, alunos, conteúdos didáticos, atividades, notas e horários escolares.

O projeto tem como objetivo facilitar a comunicação e o acesso às informações acadêmicas, oferecendo um ambiente organizado para professores e alunos acompanharem suas atividades e rotinas escolares.

A aplicação conta com uma arquitetura organizada em camadas, utilizando Spring Data JPA para persistência de dados, Spring Security para segurança e autenticação JWT para controle de acesso.

## 🚀 Tecnologias utilizadas

- **Java 21** — linguagem de programação.
- **Spring Boot** — framework para desenvolvimento da API REST.
- **Spring Web** — criação de endpoints e gerenciamento de requisições HTTP.
- **Spring Data JPA** — persistência e comunicação com o banco de dados.
- **Spring Security** — autenticação e autorização.
- **JWT** — autenticação baseada em tokens.
- **PostgreSQL** — sistema gerenciador de banco de dados.
- **Neon** — hospedagem do banco de dados PostgreSQL.
- **Maven** — gerenciamento de dependências e construção do projeto.
- **Lombok** — redução de código repetitivo.

## 📂 Estrutura do projeto

A aplicação segue uma arquitetura em camadas, separando as responsabilidades para facilitar a manutenção, organização e evolução do código.

```text
academic-platform-api/
│
└── src/
    └── main/
        ├── java/
        │   └── com/academicplatform/api/
        │       │
        │       ├── config/
        │       ├── controllers/
        │       ├── dto/
        │       │   ├── request/
        │       │   └── response/
        │       ├── enums/
        │       ├── exceptions/
        │       ├── models/
        │       ├── repositories/
        │       ├── security/
        │       └── services/
        │
        └── resources/
            └── application.properties
```

### 📁 config

Armazena as configurações gerais da aplicação, incluindo configurações de beans e componentes necessários para o funcionamento da API.

### 📁 controllers

Responsável por receber as requisições HTTP, interpretar os dados enviados pelo cliente e encaminhar as operações para a camada de serviços.

### 📁 dto

Contém os Data Transfer Objects (DTOs), utilizados para transportar informações entre o cliente e a API, evitando a exposição direta das entidades do sistema.

- **request:** objetos utilizados para receber dados enviados pelo cliente.
- **response:** objetos utilizados para estruturar os dados retornados pela API.

### 📁 enums

Armazena os tipos enumerados utilizados na aplicação, padronizando valores e categorias do sistema, como perfis de usuários, status e tipos de materiais.

### 📁 exceptions

Responsável pelo tratamento de exceções e erros da aplicação, permitindo respostas padronizadas e melhor controle das situações inesperadas.

### 📁 models

Contém as entidades que representam as estruturas de dados da aplicação e são mapeadas para as tabelas do banco de dados por meio do Jakarta Persistence (JPA).

### 📁 repositories

Responsável pelo acesso e manipulação dos dados persistidos no banco de dados, utilizando Spring Data JPA para consultas e operações sobre as entidades.

### 📁 security

Concentra os componentes relacionados à segurança da aplicação, incluindo autenticação, autorização, filtros de requisição e gerenciamento de tokens JWT.

### 📁 services

Contém as regras de negócio da aplicação, sendo responsável por executar operações, realizar validações e coordenar a comunicação entre repositories e controllers.

## 📚 Funcionalidades da plataforma

A API contempla os seguintes módulos:

- **Usuários:** gerenciamento de alunos, professores e administradores.
- **Turmas:** cadastro e organização das turmas.
- **Matérias:** gerenciamento das disciplinas e suas identificações visuais.
- **Turmas e matérias:** associação entre disciplinas, turmas e professores responsáveis.
- **Conteúdos:** organização dos assuntos disponibilizados em cada matéria.
- **Materiais:** disponibilização de documentos, apresentações, vídeos, links e outros recursos didáticos.
- **Atividades:** cadastro de provas, exercícios e trabalhos.
- **Notas:** registro de avaliações e feedbacks individuais dos alunos.
- **Horários:** organização dos horários das aulas.
- **Eventos:** gerenciamento de feriados, avisos, reuniões e datas importantes do calendário acadêmico.

## 🔐 Segurança e autenticação

A aplicação utiliza Spring Security e JWT para implementar autenticação e controle de acesso.

O sistema contempla três perfis de usuário:

- **ADMIN:** gerenciamento e administração da plataforma.
- **PROFESSOR:** gerenciamento das turmas, matérias, conteúdos, materiais, atividades e notas sob sua responsabilidade.
- **ALUNO:** consulta de conteúdos, materiais, horários, atividades, notas e informações acadêmicas.

As permissões são verificadas no backend, garantindo que cada usuário tenha acesso somente às operações e informações autorizadas para seu perfil.

## 🗄️ Banco de dados

O projeto utiliza PostgreSQL como banco de dados relacional, hospedado na plataforma Neon.

A persistência é realizada por meio do Spring Data JPA, com mapeamento das entidades e seus relacionamentos utilizando Jakarta Persistence.

## ⚙️ Configuração e execução

### Pré-requisitos

- Java 21 ou superior.
- Maven.
- Conta e banco de dados PostgreSQL no Neon.

### Clonando o repositório

```bash
git clone https://github.com/Nathsanfer/academic-platform-api.git
```

### Configurando as variáveis de ambiente

Configure as credenciais do banco de dados por meio de variáveis de ambiente, sem inserir informações sensíveis diretamente no código-fonte.

### Executando a aplicação

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

## 🛠️ Status do projeto

<kbd>Em desenvolvimento</kbd>

O projeto está em fase de desenvolvimento, com a estrutura inicial das entidades, enums e repositories estabelecida. As demais camadas e funcionalidades estão sendo implementadas progressivamente.

## 👩‍💻 Desenvolvedora

**Nathalia Santos Ferreira**

- GitHub: [@Nathsanfer](https://github.com/Nathsanfer)

---

Desenvolvido com 💜 utilizando Java e Spring Boot.
