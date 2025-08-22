# 🏦 Sistema Bancário em Java

Este projeto é um exercício de **Programação Orientada a Objetos (POO)** em Java, com foco em **encapsulamento** e **sobrescrita de métodos**.  

O objetivo é simular o cadastro e as operações básicas de uma conta bancária.

---

## 📌 Funcionalidades

- Criar conta bancária com:
  - Número da conta (imutável após a criação);
  - Nome do titular (pode ser alterado posteriormente);
  - Depósito inicial (opcional).
- Realizar **depósitos**.
- Realizar **saques**, sempre com taxa de **$ 5.00**.
- Exibir os dados da conta após cada operação.

---

## 🚀 Conceitos aplicados

- **Encapsulamento:**  
  - O saldo não pode ser alterado livremente.  
  - É alterado apenas pelos métodos `deposito()` e `saque()`.  

- **Sobrescrita do método `toString()`:**  
  - Para exibir os dados da conta em formato legível.  

- **Construtores sobrecarregados:**  
  - Um construtor com depósito inicial.  
  - Outro sem depósito inicial.




