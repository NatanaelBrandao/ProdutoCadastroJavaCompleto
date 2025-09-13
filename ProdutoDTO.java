
// Objeto de transporte entre Boundary e Control
import java.math.BigDecimal;

public class ProdutoDTO {
    public String nome;
    public int quantidade;
    public BigDecimal valor;
    public UnidadeMedida unidadeMedida;
    public String categoria;

    public Produto toEntity() {
        return new Produto(nome, quantidade, valor, unidadeMedida, categoria);
    }
}
