
// Classe principal para rodar o sistema
public class Main {
    public static void main(String[] args) {
        ProdutoRepository repository = new InMemoryProdutoRepository();
        ProdutoController controller = new ProdutoController(repository);
        TelaCadastroProduto tela = new TelaCadastroProduto(controller);
        tela.exibirMenu();
    }
}
