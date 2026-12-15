# Composição de Objetos e Enumerações em Java 🧩

Projeto prático desenvolvido em **Java** com foco na modelagem de domínio orientada a objetos, aplicando **Composição (`"tem-um"` e `"tem-muitos"`)**, **Enumerações (`Enum`)** e manipulação de coleções em memória.

---

## 🎯 Objetivo do Projeto

Demonstrar como modelar relacionamentos reais entre entidades de negócio sem depender de herança desnecessária — estruturando objetos complexos a partir da colaboração entre classes menores, coesas e especializadas.

---

## 🧠 Conceitos Aplicados

- **Composição de Objetos:** Associação direta entre entidades (ex.: um `Order` associado a um `Client` e composto por múltiplos `OrderItem`, cada um vinculado a um `Product`), garantindo baixo acoplamento e alta coesão.
- **Enumerações (`Enum`):** Uso de tipos enumerados (ex.: `OrderStatus` / `WorkerLevel`) para representar estados e categorias fixas do domínio com segurança de tipo (*type safety*).
- **Manipulação de Coleções (`List` / `ArrayList`):** Gerenciamento dinâmico de listas de itens dentro das entidades principais, com encapsulamento adequado (exposição controlada via métodos `addItem` / `removeItem`).
- **Delegação de Cálculos de Domínio:** Cada classe assume sua própria responsabilidade (ex.: `OrderItem` calcula seu `subTotal()`, enquanto `Order` soma os subtotais para retornar o `total()`), seguindo boas práticas de POO.
- **Formatação e Datas (`Date` / `SimpleDateFormat` ou `java.time`):** Tratamento e exibição estruturada de datas e valores monetários com `StringBuilder`.

---

## 📂 Estrutura do Projeto

```text
src/
 ├── application/
 │    └── Program.java          # Leitura de dados, instanciação e exibição do resumo
 └── model/
      ├── entities/             # Entidades de domínio relacionadas por composição
      └── enums/                # Tipos enumerados de status/nível do domínio
