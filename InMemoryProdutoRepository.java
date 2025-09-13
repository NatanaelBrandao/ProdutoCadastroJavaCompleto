
// Implementação simples em memória
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryProdutoRepository implements ProdutoRepository {
    private final Map<Integer, Produto> tabela = new HashMap<>();
    private final AtomicInteger sequenciaId = new AtomicInteger(1);

    @Override
    public List<Produto> findAll() {
        return new ArrayList<>(tabela.values());
    }

    @Override
    public Produto save(Produto produto) {
        int novoId = sequenciaId.getAndIncrement();
        produto.setId(novoId);
        tabela.put(novoId, produto);
        return produto;
    }

    @Override
    public Produto update(Integer id, Produto produto) {
        if (!tabela.containsKey(id)) throw new NoSuchElementException("Produto não encontrado: id=" + id);
        produto.setId(id);
        tabela.put(id, produto);
        return produto;
    }

    @Override
    public boolean delete(Integer id) {
        return tabela.remove(id) != null;
    }

    @Override
    public Optional<Produto> findById(Integer id) {
        return Optional.ofNullable(tabela.get(id));
    }

    @Override
    public boolean existsByNomeAndCategoria(String nome, String categoria) {
        return tabela.values().stream()
            .anyMatch(p -> p.getNome().equalsIgnoreCase(nome) && p.getCategoria().equalsIgnoreCase(categoria));
    }
}
