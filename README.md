# Unidade 3 — Arquitetura Limpa: Refatoração de Código

Atividade prática da disciplina de **Desenvolvimento de Aplicações e Serviços (DAS)**, com foco na separação de responsabilidades e aplicação de princípios de arquitetura limpa.

---

## Sobre a atividade

O ponto de partida foi um código em estilo *spaghetti* que realizava o cálculo do valor final de uma compra de forma desorganizada, misturando regras de negócio, acesso a dados e controle de fluxo em um único lugar.

O objetivo foi **refatorar esse código** dividindo-o em camadas bem definidas:

| Camada | Responsabilidade |
|---|---|
| **Controller** | Receber a requisição e retornar a resposta |
| **Use Case** | Orquestrar a execução entre as camadas |
| **Domain** | Concentrar todas as regras de negócio |
| **Repository** | Fornecer configurações e dados necessários |

---

## Regras de negócio implementadas

- Cliente **VIP** recebe **10% de desconto**
- Compras **acima de R$ 100** recebem **5% de desconto adicional**
- O valor final **não pode ser menor que R$ 10**

---

## Estrutura do projeto

```
src/
├── Main.java
├── controller/
│   └── CompraController.java
├── domain/
│   └── Compra.java
├── repository/
│   └── CompraRepository.java
└── usecase/
    └── CalcularCompraUseCase.java
```

### Descrição das classes

- **`Compra.java`** — Entidade de domínio. Contém a validação de entrada e o método `calcularTotal`, que aplica os descontos e o valor mínimo.
- **`CompraRepository.java`** — Fornece os parâmetros de configuração: percentual de desconto VIP, desconto por volume e valor mínimo da compra.
- **`CalcularCompraUseCase.java`** — Orquestra a execução: busca as configurações no repository e delega o cálculo ao domínio.
- **`CompraController.java`** — Ponto de entrada. Extrai os dados da requisição, chama o use case e devolve a resposta formatada.

---

## Exemplo de execução

Entrada simulada em `Main.java`:

```java
request.put("valor", 150.0);
request.put("tipo_cliente", "VIP");
```

Saída esperada:

```
Resultado: {valor_original=150.0, tipo_cliente=VIP, valor_final=128.25, status_code=200}
```

> Cálculo: R$ 150 → −10% (VIP) = R$ 135 → −5% (volume) = R$ 128,25

---

## Tecnologias

- Java (sem frameworks externos)
