Para identificar operações com **\\(O(\log N)\\)** e **\\(O(N \log N)\\)** sem precisar decorar códigos inteiros, você só precisa focar no **comportamento do espaço de busca e das repetições**.

---

### 1. Como Identificar \\(O(\log N)\\) de Primeira

O livro ensina uma regra prática central: **sempre que o espaço de trabalho do problema é dividido pela metade (ou multiplicado por 2) a cada passo, a complexidade costuma ser \\(O(\log N)\\)**.

A pergunta matemática que o logaritmo responde é: *"Quantas vezes posso dividir \\(N\\) por 2 até chegar a 1?"* (ou no caminho inverso: *quantas vezes preciso multiplicar 1 por 2 até alcançar \\(N\\)?*, ou seja, \\(2^k = N \implies k = \log_2 N\\)).

#### Padrões Clássicos no Código:
1. **Busca Binária (*Binary Search*)**:
   - A cada comparação, você descarta metade do array ordenado e pesquisa apenas no lado restante (`high = mid - 1` ou `low = mid + 1`). Se começa com 16 elementos, passa para 8, depois 4, 2 e 1.
2. **Árvores Binárias Balanceadas (BST) e Heaps**:
   - Ao buscar ou inserir em uma árvore binária balanceada, você decide descer pelo filho esquerdo ou direito. Como cada nível corta metade dos nós restantes, a profundidade máxima é aproximadamente \\(\log N\\).
3. **Laços com multiplicação ou divisão no incremento**:
   ```java
   // O(log N) - o índice dobra ou divide a cada passo
   while (n > 1) {
       n = n / 2; // ou i *= 2;
   }
   ```
4. **Contagem de dígitos ou operações com bits**:
   - Percorrer os dígitos de um número decimal tem complexidade \\(O(\log_{10} N)\\) ou os bits de um inteiro tem complexidade proporcional à quantidade de bits \\(O(\log_2 N)\\).

---

### 2. Como Identificar \\(O(N \log N)\\) de Primeira

\\(O(N \log N)\\) é a junção direta de **\\(N\\)** com **\\(\log N\\)**. Existem dois cenários principais onde ele sempre surge:

#### Cenário A: Repetir uma operação de \\(O(\log N)\\) exatamente \\(N\\) vezes
Se você tem um loop que roda \\(N\\) vezes e, dentro de cada iteração, executa algo que divide o problema pela metade ou navega numa árvore/heap:
- **Exemplo 1 (Loop + Busca Binária)**: Fazer uma busca binária dentro de um loop de tamanho \\(N\\) resulta em \\(O(N \cdot \log N)\\).
- **Exemplo 2 (Construção ingênua de Heap/BST)**: Inserir \\(N\\) elementos, um por um, em uma árvore balanceada ou Heap (onde cada inserção custa \\(O(\log N)\\)) totaliza \\(O(N \log N)\\).

#### Cenário B: Dividir para Conquistar (*Divide and Conquer*) — Ex: Merge Sort
Pense na estrutura da árvore de execução do **Merge Sort**:
1. O array de tamanho \\(N\\) é quebrado pela metade sucessivamente até chegarmos em sub-arrays de tamanho 1 (isso gera **\\(\log N\\)** níveis de divisão).
2. Em cada um desses níveis, intercalar (*merge*) todos os pedaços exige percorrer e comparar todos os elementos daquele nível (o que dá **\\(O(N)\\)** de trabalho por nível).
3. Multiplicando a quantidade de níveis pelo trabalho feito em cada um: **\\(\log N \text{ níveis} \times O(N) \text{ por nível} = O(N \log N)\\)**.

> **Regra prática para o LeetCode**: qualquer ordenação baseada em comparações (como `Arrays.sort(arr)` no Java para objetos ou tipos primitivos com QuickSort/MergeSort/TimSort) tem complexidade esperada de **\\(O(N \log N)\\)**.

---

### Resumo para Consultar Rápido

| Padrão | Complexidade | O que procurar no problema? |
| :--- | :--- | :--- |
| **Corta pela metade** | **\\(O(\log N)\\)** | Busca binária, laço com `i *= 2` ou `n /= 2`, travessia da raiz à folha em árvore balanceada. |
| **Corta pela metade + Processa tudo** | **\\(O(N \log N)\\)** | Algoritmos de ordenação (`Arrays.sort()`), Merge Sort, ou um loop que chama inserção em Heap/BST a cada rodada. |

---

💡 Que tal testarmos se você pega isso de cabeça com dois pequenos trechos de código em Java do livro para você classificar a complexidade antes de irmos para a Questão 1.1?