# Sistema de Cadastro de Produto (Java + UML + BCE)

Este pacote contém a implementação completa do caso de uso **Cadastrar Produto**, baseado nos diagramas UML e no modelo **Boundary-Control-Entity (BCE)**.

---
## Estrutura dos Arquivos

1. **UnidadeMedida.java**
   - Enum com as unidades possíveis (UN, KG, L, etc.).
   - Relaciona-se com a classe `Produto` (atributo `unidadeMedida`).
   - Aparece no **Diagrama de Classes** como tipo associado.

2. **Produto.java**
   - Classe **Entity** (BCE).
   - Representa o produto no sistema.
   - Atributos: `id`, `nome`, `quantidade`, `valor`, `unidadeMedida`, `categoria`.
   - Métodos principais: `validarDados()`, `visualizar()`.
   - Ligado ao caso de uso **Cadastrar Produto** como a entidade persistida.

3. **ProdutoDTO.java**
   - Objeto de transporte (DTO = Data Transfer Object).
   - Usado pela `TelaCadastroProduto` para enviar dados ao `ProdutoController`.
   - Converte-se em `Produto` via `toEntity()`.

4. **ProdutoRepository.java**
   - Interface de persistência (camada de infra).
   - Define operações CRUD: `save`, `update`, `delete`, `findById`.
   - No **Diagrama de Classes**, aparece como dependência da camada Control.

5. **InMemoryProdutoRepository.java**
   - Implementação em memória de `ProdutoRepository`.
   - Simula banco de dados usando `HashMap`.
   - Facilita testes sem precisar de banco real.

6. **ProdutoController.java**
   - Classe **Control** (BCE).
   - Contém a lógica de negócio para validar e cadastrar produtos.
   - Métodos: `cadastrarProduto`, `editarProduto`, `excluirProduto`, `visualizarProduto`.
   - Faz a mediação entre a tela (Boundary) e a entidade (Entity).

7. **TelaCadastroProduto.java**
   - Classe **Boundary** (BCE).
   - Responsável por interagir com o usuário (via console).
   - Coleta os dados, cria `ProdutoDTO` e chama `ProdutoController`.

8. **Main.java**
   - Ponto de entrada do sistema.
   - Conecta tudo: cria `repository`, `controller` e `tela`, depois chama `exibirFormularioCadastro()`.

---
## Conexão com os Diagramas UML

- **Diagrama de Caso de Uso**
  - Caso de uso principal: **Cadastrar Produto**.
  - Ator: Usuário/Funcionário.
  - Fluxo: Usuário → `TelaCadastroProduto` → `ProdutoController` → `Produto` (armazenado em `Repository`).

- **Diagrama de Classes**
  - `Produto` é a entidade central.
  - `ProdutoDTO` conecta Boundary ↔ Control.
  - `ProdutoController` contém a lógica de negócio.
  - `ProdutoRepository` abstrai a persistência (implementada em memória).
  - `UnidadeMedida` é um tipo associado a `Produto`.

---
## Modelo BCE (Boundary, Control, Entity)

- **Boundary** → `TelaCadastroProduto`
- **Control** → `ProdutoController`
- **Entity** → `Produto`

O **Main** apenas conecta as camadas e inicializa o sistema.
O **Repository** apoia a persistência, mas não faz parte direto do BCE clássico (é um detalhe de implementação).

---
## Como Executar

1. Compile os arquivos:

   ```bash
   javac *.java
   ```

2. Execute o sistema:

   ```bash
   java Main
   ```

3. Informe os dados solicitados pelo console para cadastrar um produto.
