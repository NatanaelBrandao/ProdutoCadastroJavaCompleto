
// Classe Control (UML: Control)
import java.util.NoSuchElementException;
import java.util.List;




public class ProdutoController {
    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto cadastrarProduto(ProdutoDTO dto) {
        Produto entidade = dto.toEntity();
        if (!entidade.validarDados()) {
            throw new IllegalArgumentException("Dados do produto inválidos.");
        }
        if (repository.existsByNomeAndCategoria(entidade.getNome(), entidade.getCategoria())) {
            throw new IllegalStateException("Já existe produto com mesmo nome e categoria.");
        }
        return repository.save(entidade);
    }

    public List<String> listarProdutos() {
        return repository.findAll()
                .stream()
                .map(Produto::visualizar)
                .toList();
    }

    public Produto editarProduto(Integer id, ProdutoDTO dto) {
        Produto atualizado = dto.toEntity();
        if (!atualizado.validarDados()) {
            throw new IllegalArgumentException("Dados do produto inválidos.");
        }
        return repository.update(id, atualizado);
    }

    public void excluirProduto(Integer id) {
        boolean ok = repository.delete(id);
        if (!ok) throw new NoSuchElementException("Produto não encontrado para exclusão: id=" + id);
    }

    public String visualizarProduto(Integer id) {
        return repository.findById(id)
                .map(Produto::visualizar)
                .orElseThrow(() -> new NoSuchElementException("Produto não encontrado: id=" + id));
    }
}
