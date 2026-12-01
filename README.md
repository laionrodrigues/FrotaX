<div align="center">

<img src="src/imagens/Logo.png" alt="FrotaX" width="160">

# 🚗 FrotaX

**Sistema de gestão de frota e locação de veículos feito em Java + Swing**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Interface-Swing-5382A1?style=for-the-badge)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow?style=for-the-badge)

</div>

---

## 📌 Sobre o projeto

O **FrotaX** é um sistema desktop para uma locadora controlar a frota, os clientes e os aluguéis.
Foi desenvolvido como projeto acadêmico no **2º período de Engenharia de Software**, com o objetivo de praticar **Programação Orientada a Objetos** em um sistema com cara de produto real.

## ✨ Funcionalidades

- 🔐 **Login** de acesso ao sistema
- 🚙 **Veículos**: cadastro, listagem e remoção de carros, motos, camionetes e caminhões
- 👤 **Clientes**: cadastro com validação real de **CPF** e **CNH**, listagem e remoção
- 🧾 **Locação**: simulação do valor e aluguel de um veículo para um cliente
- 🔁 **Devolução**: encerramento do aluguel, que deixa o veículo disponível de novo
- 💰 **Financeiro**: visão dos veículos e dos clientes com aluguel ativo

## 📏 Regras de negócio

| Regra | Valor |
|---|---|
| Idade mínima do cliente | 21 anos |
| Tempo mínimo de locação | 6 horas |
| Ano do veículo aceito | de 6 anos atrás até o próximo ano |
| Locações por cliente | 1 ativa por vez |
| Placa | 7 caracteres (letras e números) |

**Preço base por hora**

| Tipo | Preço/hora |
|---|---|
| 🏍️ Moto | R$ 25,00 |
| 🚗 Carro | R$ 50,00 |
| 🛻 Camionete | R$ 200,00 |
| 🚛 Caminhão | R$ 350,00 |

> 💡 **Desconto por idade do veículo:** cada ano de uso dá **1% de desconto** no preço da hora.
> Exemplo: um carro de 3 anos sai por R$ 48,50/h em vez de R$ 50,00/h.

## 🧠 Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Encapsulamento** | Atributos `private` com validação nos `set` (ex.: `Cliente`, `Veiculo`) |
| **Herança** | `Carro`, `Moto`, `Camionete` e `Caminhao` herdam de `Veiculo` |
| **Classe abstrata** | `Veiculo` não pode ser instanciada diretamente |
| **Interfaces** | `Alugavel`, `Repositorio<T>` e `CalculadoraAluguel` |
| **Generics** | `Repositorio<T>`, usado por `GerenciadorCliente` e `GerenciadorVeiculo` |
| **Tratamento de exceções** | `IllegalArgumentException` e `IllegalStateException` exibidas nas telas |
| **Separação em camadas** | `modelo` → `service` → `visao` |

## 🗂️ Estrutura

```
src/
├── modelo/    → entidades (Veiculo, Carro, Moto, Cliente, Locacao...)
├── service/   → regras de negócio (gerenciadores e Financeiro)
├── util/      → validações e formatações (CPF, CNH, placa, moeda)
├── visao/     → telas Swing
├── imagens/   → logo e imagens das telas
└── teste/     → Main para testes rápidos sem interface
```

```mermaid
classDiagram
    class Alugavel {
        <<interface>>
    }
    class Veiculo {
        <<abstract>>
    }
    class Repositorio~T~ {
        <<interface>>
    }
    class CalculadoraAluguel {
        <<interface>>
    }
    Alugavel <|.. Veiculo
    Veiculo <|-- Carro
    Veiculo <|-- Moto
    Veiculo <|-- Camionete
    Veiculo <|-- Caminhao
    Repositorio <|.. GerenciadorCliente
    Repositorio <|.. GerenciadorVeiculo
    CalculadoraAluguel <|.. Financeiro
    Locacao --> Cliente
    Locacao --> Veiculo
    Financeiro --> Locacao
```

## ▶️ Como executar

**Pré-requisitos:** JDK compatível com o configurado no projeto (`nbproject/project.properties`) e Apache NetBeans.

1. Clone o repositório
   ```bash
   git clone https://github.com/laionrodrigues/frotax.git
   ```
2. Abra a pasta no **NetBeans** (*File → Open Project*)
3. Rode o projeto (**F6**). A classe principal é `visao.TelaLoguin`
4. Entre com:

   | Login | Senha |
   |---|---|
   | `admin` | `admin` |

## 🚧 Próximos passos

- [ ] Persistência dos dados em arquivo (CSV), para não perder tudo ao fechar
- [ ] Registrar data de início e devolução da locação
- [ ] Editar clientes e veículos
- [ ] Impedir a remoção de veículo ou cliente com aluguel ativo
- [ ] Relatório de faturamento

## 👥 Autores

| [<img src="https://github.com/laionrodrigues.png" width="80"><br>**Laion Rodrigues**](https://github.com/laionrodrigues) | **Matheus Rosa** |
|:---:|:---:|

---

<div align="center">
Projeto acadêmico · Engenharia de Software · 2º período
</div>
