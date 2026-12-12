# SMECEL Contratos

Sistema web simples para gerenciar os **contratos comerciais** de uma empresa que fornece um Sistema Integrado de Gestão Educacional (SIGE) a **municípios**, contratados principalmente por licitação pública. Projeto acadêmico da disciplina de Programação Orientada a Objetos.

## Objetivo

Controlar municípios, contratos, mensalidades e pagamentos, facilitando o acompanhamento financeiro e contratual (o que está pago, pendente ou vencido).

## Tecnologias

Java 17 · Spring Boot 3.5 · Spring MVC · Spring Data JPA · Spring Security · Thymeleaf · MySQL · Bootstrap 5 (CDN) · Maven

## Funcionalidades

- **Início (dashboard):** municípios, contratos ativos, valor mensal dos ativos, mensalidades pagas / pendentes / vencidas.
- **Municípios:** cadastrar, listar, editar e excluir.
- **Contratos:** cadastrar, listar, visualizar, editar e excluir. Ao cadastrar, é possível **gerar as mensalidades** automaticamente conforme a vigência.
- **Mensalidades:** listagem com filtro por situação (Pendente, Paga, Vencida).
- **Pagamentos:** registrar o pagamento de uma mensalidade (PIX, transferência ou ordem bancária) e cancelar o registro.

- **Login e cadastro de usuários:** todas as páginas exigem login. Na primeira execução, clique em *Cadastre-se* para criar a conta (nome, e-mail e senha de 8 a 72 caracteres).

Segurança (Spring Security): senha gravada com **BCrypt** (nunca em texto puro), proteção **CSRF** nos formulários, cookie de sessão HttpOnly/SameSite, sessão renovada no login, mensagem de login genérica (não revela se o e-mail existe) e logout por POST. O cadastro é aberto a qualquer pessoa; em produção seria preciso restringi-lo. Não há bloqueio contra tentativas repetidas de senha. Classes: `SegurancaConfig`, `UsuarioService` (implementa `UserDetailsService`), `Usuario`, `AutenticacaoController`.

Regras principais: contrato exige município; término não pode ser anterior ao início; valores positivos; um único pagamento por mensalidade (e integral); exclusões com dependências são bloqueadas com mensagem. Mensalidade é **vencida** quando o vencimento é anterior a hoje e não há pagamento.

## Estrutura do projeto

```
src/main/java/br/com/smecel/contratos
├── ContratosApplication.java
├── model/        entidades e classes de domínio
├── repository/   interfaces Spring Data JPA
├── service/      regras de negócio (+ DadosDemonstracao)
├── controller/   requisições e navegação
└── enums/        enumerações
src/main/resources
├── templates/    páginas Thymeleaf (fragments, municipios, contratos, mensalidades, pagamentos)
├── static/       css/estilo.css e js/app.js
└── application.properties
```

## Banco de dados

1. Tenha o MySQL rodando em `localhost:3306` (o Laragon serve).
2. Ajuste usuário e senha em `src/main/resources/application.properties` (padrão: `root`, senha vazia).
3. O banco `smecel_contratos` e as tabelas são criados automaticamente na primeira execução.

Se o MySQL 8 reclamar de `Public Key Retrieval`, acrescente `&allowPublicKeyRetrieval=true` à URL.

## Como executar

Requisitos: JDK 17+ e Maven (ou a IDE com Maven).

```bash
mvn spring-boot:run
```

Acesse <http://localhost:8080>.

### Dados fictícios

Com `smecel.dados-demonstracao=true` (padrão), se o banco estiver vazio a classe `DadosDemonstracao` cadastra 4 municípios, 3 contratos (um por modalidade), mensalidades geradas e alguns pagamentos, resultando em mensalidades pagas, pendentes e vencidas. Para desligar, use `false`.

## Conceitos de POO utilizados

| Conceito | Onde |
|---|---|
| **Classes e objetos** | Entidades `Municipio`, `Contrato`, `Mensalidade`, `Pagamento` (pacote `model`). |
| **Encapsulamento** | Atributos privados com getters/setters explícitos em todas as entidades; `Municipio.setUf()` normaliza para maiúsculas. |
| **Herança** | `Municipio`, `Contrato`, `Mensalidade` e `Pagamento` herdam o `id` de `EntidadeBase`. `PagamentoPix`, `PagamentoTransferencia` e `PagamentoOrdemBancaria` herdam de `FormaPagamento`. |
| **Classe abstrata** | `EntidadeBase` e `FormaPagamento` (método abstrato `processarRegistro(BigDecimal)`). |
| **Polimorfismo** | `Pagamento.getForma()` devolve uma `FormaPagamento`; `PagamentoService.registrar()` chama `processarRegistro()` sem saber qual subclasse é. Cada subclasse sobrescreve o método com sua mensagem. A escolha da subclasse está em `TipoPagamento.criarForma()`. |
| **Interface** | `Descritivel` (`getDescricao()`), implementada por `Municipio`, `Contrato`, `Mensalidade` e `Pagamento`; usada nas telas e nas mensagens de erro de exclusão (`MunicipioService.excluir()`, `ContratoService.excluir()`). |
| **Associação** | `Contrato` → `Municipio` (`@ManyToOne`); `Mensalidade` → `Contrato`; `Pagamento` → `Mensalidade` (`@OneToOne`). |
| **Agregação** | `Municipio` possui uma lista de `Contrato` (`getContratos()`): o município existe sem contratos. |
| **Composição** | `Contrato` é dono de suas `Mensalidade` (`adicionarMensalidade()`, `cascade` + `orphanRemoval`): sem contrato, não existem mensalidades. Da mesma forma, `Mensalidade` é dona do seu `Pagamento`. |
| **Enums com comportamento** | `SituacaoMensalidade`, `SituacaoContrato`, `ModalidadeContratacao`, `TipoPagamento` (descrição e cor da etiqueta). |

Outros pontos de código: `Mensalidade.getSituacao()` calcula Pendente/Paga/Vencida; `ContratoService.gerarMensalidades()` gera as parcelas; `PagamentoService.cancelar()` remove o pagamento e a mensalidade volta a ficar em aberto.
