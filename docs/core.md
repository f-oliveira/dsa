### 1. Manipulação de Strings e String Builder

- Em Java, objetos String são imutáveis4. Concatenar strings repetidamente com + dentro de um laço cria cópias intermediárias e leva a uma complexidade de tempo $O(x \cdot n^2)$

- O livro enfatiza o uso obrigatório de StringBuilder para construir strings em tempo linear amortizado $O(n)$, aproveitando um array redimensionável interno