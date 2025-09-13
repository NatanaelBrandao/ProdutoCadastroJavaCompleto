
// Interface de persistência (UML: camada infra)
import java.util.Optional;
import java.util.List;

public interface ProdutoRepository {
    Produto save(Produto produto);
    Produto update(Integer id, Produto produto);
    boolean delete(Integer id);
    Optional<Produto> findById(Integer id);
    boolean existsByNomeAndCategoria(String nome, String categoria);

    // Novo método:
    List<Produto> findAll();
}

