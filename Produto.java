
// Classe Entity que representa o Produto (UML: Entity)
import java.math.BigDecimal;

public class Produto {
    private Integer id;
    private String nome;
    private int quantidade;
    private BigDecimal valor;
    private UnidadeMedida unidadeMedida;
    private String categoria;

    public Produto(String nome, int quantidade, BigDecimal valor, UnidadeMedida unidadeMedida, String categoria) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.valor = valor;
        this.unidadeMedida = unidadeMedida;
        this.categoria = categoria;
    }

    public Produto(Integer id, String nome, int quantidade, BigDecimal valor, UnidadeMedida unidadeMedida, String categoria) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.valor = valor;
        this.unidadeMedida = unidadeMedida;
        this.categoria = categoria;
    }

    public boolean validarDados() {
        if (nome == null || nome.isBlank()) return false;
        if (quantidade < 0) return false;
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) return false;
        if (unidadeMedida == null) return false;
        if (categoria == null || categoria.isBlank()) return false;
        return true;
    }

    public String visualizar() {
        return String.format(
            "Produto{id=%s, nome='%s', quantidade=%d, valor=%s, unidade=%s, categoria='%s'}",
            id, nome, quantidade, valor, unidadeMedida, categoria
        );
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public UnidadeMedida getUnidadeMedida() { return unidadeMedida; }
    public void setUnidadeMedida(UnidadeMedida unidadeMedida) { this.unidadeMedida = unidadeMedida; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
