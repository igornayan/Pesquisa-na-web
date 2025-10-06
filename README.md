# Web Search Simulator - Padrão Strategy (Design Patterns)

Este projeto demonstra a implementação do **Padrão Strategy** para aplicar filtros em tempo de execução e o **Padrão Observer** para notificar objetos interessados (observadores) apenas quando uma consulta atende a um critério específico.

## Estrutura do Projeto

- **`WebSearchModel.java` (Model/Subject)**:
    - O objeto central que simula a busca e notifica.
    - Contém a interface **`QueryObserver`** (Observer) e a interface **`QueryFilterStrategy`** (Strategy).
    - Armazena observadores junto com sua estratégia de filtro.

- **`Snooper.java` (Client/Observer)**:
    - O objeto observador. Ele instancia e registra dois observadores e suas respectivas estratégias de filtro no `WebSearchModel`.
    - Contém as classes internas que implementam as estratégias de filtragem concretas: **`FriendFilterStrategy`** e **`LengthyQueryFilterStrategy`**.

- **`Main.java`**:
    - Contém a lógica de inicialização para configurar o sistema, conectar o `Snooper` ao `WebSearchModel` e iniciar o processo de "busca".

## Exemplo de Saída

A saída demonstra que cada observador é notificado apenas se a consulta do arquivo (`Hamlet.txt`) satisfizer a estratégia de filtro que lhe foi atribuída.

Oh Yes!
Friends to this ground.\
So long....
Enter KING CLAUDIUS, QUEEN GERTRUDE, HAMLET, POLONIUS, LAERTES, VOLTIMAND, CORNELIUS, Lords, and Attendants\
Oh Yes!
And let thine eye look like a friend on Denmark.\
Oh Yes!
Sir, my good friend; I'll change that name with you:\
.\
.\
.