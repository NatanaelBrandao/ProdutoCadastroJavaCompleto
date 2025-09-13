
// Classe Boundary (UML: Boundary)
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;



public class TelaCadastroProduto {

    public void exibirMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            int opcao = Integer.parseInt(sc.nextLine());

            if (opcao == 1) {
                exibirFormularioCadastro();
            } else if (opcao == 2) {
                System.out.println("\n=== PRODUTOS CADASTRADOS ===");
                controller.listarProdutos().forEach(System.out::println);
            } else if (opcao == 0) {
                break;
            } else {
                System.out.println("Opção inválida!");
            }
        }
    }

    private final ProdutoController controller;

    public TelaCadastroProduto(ProdutoController controller) {
        this.controller = controller;
    }

    public void exibirFormularioCadastro() {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ROOT);

        System.out.println("=== CADASTRAR PRODUTO ===");
        ProdutoDTO dto = new ProdutoDTO();

        System.out.print("Nome: ");
        dto.nome = sc.nextLine();

        System.out.print("Quantidade: ");
        dto.quantidade = Integer.parseInt(sc.nextLine());

        System.out.print("Valor: ");
        dto.valor = new BigDecimal(sc.nextLine());

        System.out.print("Unidade de Medida (UN, KG, G, L, ML, CX): ");
        dto.unidadeMedida = UnidadeMedida.valueOf(sc.nextLine().trim().toUpperCase());

        System.out.print("Categoria: ");
        dto.categoria = sc.nextLine();

        try {
            Produto salvo = controller.cadastrarProduto(dto);
            System.out.println("\nProduto cadastrado com sucesso!");
            System.out.println(salvo.visualizar());
        } catch (Exception e) {
            System.out.println("\nFalha ao cadastrar: " + e.getMessage());
        }
    }
}
