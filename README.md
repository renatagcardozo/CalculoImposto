# Cálculo de Tributos de Produtos (Java)

Projeto em **Java** com menu interativo no console para calcular o valor de tributos de produtos de acordo com a categoria, utilizando interface e classes específicas por tipo de produto[cite: 1, 2, 3, 4, 5, 6].

## 📋 Regras de Tributação

Cada categoria implementa o cálculo do imposto sobre o preço informado (`float`):

* **Alimentação (`Alimentacao`):** `1%` (`0.01f`)[cite: 1]
* **Saúde e Bem Estar (`SaudeBemEstar`):** `1.5%` (`0.015f`)[cite: 5]
* **Vestuário (`Vestuario`):** `2.5%` (`0.025f`)[cite: 6]
* **Cultura (`Cultura`):** `4%` (`0.04f`)[cite: 2]

## 🧩 Estrutura do Projeto

* `Imposto.java` — Interface que define o método `calcularImposto()`[cite: 3].
* `Alimentacao.java` — Implementação do cálculo de imposto para alimentação[cite: 1].
* `SaudeBemEstar.java` — Implementação do cálculo de imposto para saúde e bem-estar[cite: 5].
* `Vestuario.java` — Implementação do cálculo de imposto para vestuário[cite: 6].
* `Cultura.java` — Implementação do cálculo de imposto para cultura[cite: 2].
* `Main.java` — Menu interativo via `Scanner` para escolher a categoria, informar o valor do produto e exibir o imposto calculado[cite: 4].

## ▶️ Como Executar

1. Clone o repositório:
   ```bash
   git clone [https://github.com/renatagcardozo/NOME-DO-REPOSITORIO.git](https://github.com/renatagcardozo/NOME-DO-REPOSITORIO.git)
