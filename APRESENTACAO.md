# Roteiro de apresentação (máx. 10 minutos)

Tenha a IDE e o navegador (<http://localhost:8080>) abertos, com a aplicação rodando e os dados fictícios carregados.

## Parte 1 – Conceitos de POO no código (≈ 4 min)

| Tempo | O que mostrar | O que dizer |
|---|---|---|
| 0:00–0:30 | Pacotes `model`, `repository`, `service`, `controller`, `enums` | Arquitetura MVC: o controller recebe a requisição, o service aplica as regras, o repository acessa o banco, o model representa o domínio. |
| 0:30–1:15 | `EntidadeBase` e `Municipio` | **Classe abstrata e herança:** o `id` fica em um só lugar. **Encapsulamento:** atributos privados, getters/setters explícitos (`setUf` normaliza para maiúsculas). |
| 1:15–2:30 | `FormaPagamento`, `PagamentoPix`, `PagamentoTransferencia`, `PagamentoOrdemBancaria`, `TipoPagamento.criarForma()` | **Polimorfismo:** a classe abstrata declara `processarRegistro()`, cada filha sobrescreve. Em `PagamentoService.registrar()` o método é chamado sem saber qual é a subclasse. |
| 2:30–3:00 | `Descritivel` | **Interface:** contrato simples (`getDescricao()`), implementado por quatro entidades e usado nas telas e mensagens. |
| 3:00–4:00 | `Contrato` (`mensalidades`, `adicionarMensalidade`), `Municipio` (`contratos`), `Mensalidade.getSituacao()` | **Associação**, **agregação** (município × contratos) e **composição** (contrato × mensalidades: sem contrato, não há mensalidade). |

## Parte 2 – Demonstração prática (≈ 5 min 30 s)

| Tempo | Ação | Resultado esperado |
|---|---|---|
| 4:00–4:30 | **Cadastre-se / login** (conta nova), depois **Início** | Indicadores: municípios, contratos ativos, valor mensal, pagas, pendentes e vencidas. |
| 4:30–5:15 | **Municípios** → *Novo município* (mostrar erro com campos vazios, depois preencher e salvar) | Validação e mensagem de sucesso; município na lista. |
| 5:15–7:00 | **Contratos** → *Novo contrato* para o município criado, com início hoje e término daqui a 12 meses, mantendo marcada a opção de gerar mensalidades. Mostrar antes o erro de término anterior ao início | Contrato salvo e tela de detalhes com 12 mensalidades geradas. |
| 7:00–8:30 | Em uma mensalidade, **Registrar pagamento** (PIX) | Mensagem do polimorfismo ("PIX de R$ ... registrado") e a mensalidade fica **Paga**. Tentar pagar de novo ou com valor menor para mostrar as regras. |
| 8:30–9:00 | **Pagamentos** → *Cancelar pagamento* | A mensalidade volta a Pendente (ou Vencida). |
| 9:00–9:30 | **Mensalidades** com filtro *Vencida*; tentar excluir um município com contrato | Etiquetas coloridas; mensagem de exclusão bloqueada. |
| 9:30–10:00 | Voltar ao **Início** | Indicadores atualizados. Encerrar resumindo os conceitos. |
