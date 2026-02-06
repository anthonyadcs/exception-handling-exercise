# 💳 Exercício de Tratamento de Exceções – Conta Bancária (Java)

> ⚠️ **Importante:**  
> Esta é **a minha resolução** do exercício do curso de Java do Nélio Alves.  
> Ela pode **não refletir exatamente** a solução final do professor, pois foi mantida como **registro da minha evolução e aprendizado**.

---

## 📌 Sobre o exercício

Este projeto tem como objetivo praticar **tratamento de exceções em Java**, aplicando **regras de negócio no domínio**, por meio de uma simulação simples de uma **conta bancária**.

O foco principal é garantir que validações críticas não fiquem na camada de aplicação, mas sim encapsuladas na entidade.

---

## 🧠 Conceitos trabalhados

- Tratamento de exceções com `try / catch`
- Criação de **exceções personalizadas**
- Separação entre camada de aplicação e domínio
- Encapsulamento de regras de negócio
- Boas práticas de orientação a objetos

---

## 🏦 Regras de negócio

O método de saque (`withdraw`) lança exceção quando:

- O valor do saque excede o **saldo disponível**
- O valor do saque excede o **limite de saque da conta**

Essas validações são realizadas diretamente na entidade de domínio.

---
Este repositório serve como:

- Material de estudo
- Registro de aprendizado
- Referência futura para revisão de conceitos
- Demonstração de evolução em Java e OO

