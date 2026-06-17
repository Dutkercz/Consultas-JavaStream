package streams;

import java.time.Month;

public class StreamApplicationRun{

    public static void main(String[] args) {

        ProdutoService produtoService = new ProdutoService();

        System.out.println("\n==================================================");
        System.out.println("====== EXECUTANDO AS CONSULTAS JAVA STREAM ======");
        System.out.println("==================================================\n");

        System.out.println(">>> 1. Nomes de todos os produtos:");
        produtoService.streamNomeDosProdutos().forEach(nome -> System.out.println("   - " + nome));

        System.out.println("\n>>> 2. Nomes concatenados para relatório:");
        System.out.println("   " + produtoService.streamNomesConcatenados());


        System.out.println("\n>>> 3. Produtos do tipo COMPUTADOR:");
        produtoService.streamProdutosPorType(TypeProduto.COMPUTADOR)
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto()));

        System.out.println("\n>>> 4. Produtos com preço maior ou igual a R$ 4500.0:");
        produtoService.streamProdutosPorPreco(4500.0)
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto() + " (R$ " + p.getPreco() + ")"));

        System.out.println("\n>>> 5. Produtos na faixa de preço entre R$ 100.0 e R$ 1000.0:");
        produtoService.streamProdutosPorFaixaDePreco(100.0, 1000.0)
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto() + " (R$ " + p.getPreco() + ")"));

        System.out.println("\n>>> 6. Apenas produtos ativos no sistema:");
        produtoService.stremProdutosAtivos()
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto() + " [Ativo]"));

        System.out.println("\n>>> 7. Buscar produto específico por ID (123):");
        try {
            Produto pId = produtoService.streamProdutosPorId("123");
            System.out.println("   - Encontrado: " + pId.getNomeProduto());
        } catch (Exception e) {
            System.out.println("   - Erro: " + e.getMessage());
        }


        // 3. OPERAÇÕES MATEMÁTICAS E VALIDAÇÕES
        System.out.println("\n>>> 8. Soma simples de todos os preços: R$ " + produtoService.streamTotalDosProdutos());

        System.out.println(">>> 9. Faturamento total acumulado (Preço x Qtd) dos produtos ativos: R$ " + produtoService.somaProdutosAtivos());

        System.out.println(">>> 10. Média de preço dos produtos: R$ " + String.format("%.2f", produtoService.streamMediaDePreco()));

        System.out.println(">>> 11. Quantidade de itens do tipo PERIFERICO: " + produtoService.streamContarProdutosPorTipo(TypeProduto.PERIFERICO));

        System.out.println(">>> 12. Todos os produtos custam mais que R$ 50.0? " + (produtoService.streamTodosSaoMaisCarosQue(50.0) ? "Sim" : "Não"));

        System.out.println(">>> 13. Nenhum produto está esgotado? " + (produtoService.streamNenhumEsgotado() ? "Sim" : "Não"));


        System.out.println("\n>>> 14. Top 2 produtos mais caros:");
        produtoService.streamTop2MaisCaros()
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto() + " (R$ " + p.getPreco() + ")"));

        System.out.println("\n>>> 15. Ordenados por Preço (Decrescente):");
        produtoService.streamOrdenadosPorPrecoDecrescente()
                      .forEach(p -> System.out.println("   - R$ " + p.getPreco() + " | " + p.getNomeProduto()));

        System.out.println("\n>>> 16. Ordenados por Nome (A-Z):");
        produtoService.streamOndenadosPorNome()
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto()));

        System.out.println("\n>>> 17. Ordenados por Tipo composto com Nome:");
        produtoService.streamOrdenadosPorTipoENome()
                      .forEach(p -> System.out.println("   - [" + p.getTypeProduto() + "] " + p.getNomeProduto()));


        // 5. EXTREMOS E CONSULTAS DE DATA
        System.out.println("\n>>> 18. Produto mais barato do catálogo:");
        System.out.println("   - " + produtoService.streamProdutoMaisBarato().getNomeProduto() + " (R$ " + produtoService.streamProdutoMaisBarato().getPreco() + ")");

        System.out.println("\n>>> 19. Produto mais antigo cadastrado:");
        Produto antigo = produtoService.streamProdutoMaisAntigo();
        System.out.println("   - " + antigo.getNomeProduto() + " | Data: " + antigo.getDataCadastro());

        System.out.println("\n>>> 20. Produtos cadastrados no ano de 2026:");
        produtoService.streamProdutosPorAno(2026)
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto() + " (" + p.getDataCadastro() + ")"));

        System.out.println("\n>>> 21. Produtos cadastrados no mês de Fevereiro:");
        produtoService.streamProdutosPorMes(Month.FEBRUARY)
                      .forEach(p -> System.out.println("   - " + p.getNomeProduto() + " (" + p.getDataCadastro() + ")"));

        System.out.println("\n>>> 22. Algum produto foi lançado no dia de hoje? " + (produtoService.streamTemLancamentoHoje() ? "Sim" : "Não"));

        System.out.println("\n==================================================");
        System.out.println("============= FIM DA EXECUÇÃO DO RUNNER =============");
        System.out.println("==================================================\n");
    }
}
