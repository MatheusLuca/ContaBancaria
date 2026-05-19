# Banco

Aplicação bancária em Java executada pelo terminal. Permite criar contas, realizar depósitos e saques com taxa fixa por operação de saque.

## Funcionalidades

- Criar conta com depósito inicial
- Criar conta sem saldo inicial
- Depositar valores
- Sacar valores (taxa de R$ 5,00 por saque)
- Consultar informações da conta (titular, número e saldo)

## Estrutura do projeto

```
src/br/com/fiap/banco/
├── model/
│   └── Conta.java          # Modelo da conta bancária
├── service/
│   └── MenuService.java    # Textos dos menus do console
└── view/
    └── Main.java           # Ponto de entrada da aplicação
```

## Requisitos

- Java JDK 17 ou superior (necessário para text blocks em `Conta.java`)

## Como executar

Na raiz do projeto:

```bash
javac -d out src/br/com/fiap/banco/model/Conta.java src/br/com/fiap/banco/service/MenuService.java src/br/com/fiap/banco/view/Main.java
java -cp out br.com.fiap.banco.view.Main
```

No IntelliJ IDEA, abra o projeto e execute a classe `Main` em `src/br/com/fiap/banco/view/Main.java`.

## Uso

### Menu principal

| Opção | Ação |
|-------|------|
| `1` | Criar conta e informar valor de depósito inicial |
| `0` | Criar conta sem depósito inicial (saldo zero) |
| `2` | Encerrar o programa |

### Menu de operações (após criar a conta)

| Opção | Ação |
|-------|------|
| `1` | Sacar (desconta o valor + taxa de R$ 5,00) |
| `0` | Depositar |
| `2` | Voltar ao menu principal |

## Regras de negócio

- Cada saque cobra uma taxa fixa de **R$ 5,00**
- O saque só é permitido se o saldo cobrir valor solicitado + taxa
- Depósitos são somados diretamente ao saldo da conta
