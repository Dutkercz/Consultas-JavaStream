package streams;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


public class ProdutoService {

    private  List<Produto> produtos=new ArrayList<>();
    public void init() {
      produtos = new ArrayList<>(List.of(
  new Produto("123","micro lenovo",TypeProduto.COMPUTADOR,4000.,2, true, LocalDate.of(2026, 1, 15)),
            new Produto("456","micro hp",TypeProduto.COMPUTADOR,6000.,2, true, LocalDate.of(2026, 5, 20)),
            new Produto("789","acer nitro v",TypeProduto.COMPUTADOR, 4500.,1, true, LocalDate.of(2026, 2, 18)),
            new Produto("145","POCO 12",TypeProduto.CELULAR, 4500.,3, false, LocalDate.of(2022, 3, 15)),
            new Produto("256","Teclado USB",TypeProduto.PERIFERICO, 120.,5, false, LocalDate.of(2022, 2, 22)),
            new Produto("532","Mouse Gamer",TypeProduto.PERIFERICO, 250.,0, true, LocalDate.now()),
            new Produto("641","Monitor 24 IPS",TypeProduto.PERIFERICO, 899.,4, true, LocalDate.of(2024, 8, 05)),
            new Produto("852","iPhone 15 Pro",TypeProduto.CELULAR, 7200.,1, true, LocalDate.of(2026, 4, 12)),
            new Produto("963","Fone Bluetooth",TypeProduto.PERIFERICO, 180.,15, true, LocalDate.of(2023, 1, 30)),
            new Produto("159","Cadeira Gamer",TypeProduto.PERIFERICO, 1350.,2, false, LocalDate.of(2024, 12, 25)),
            new Produto("357","MacBook Air M2",TypeProduto.COMPUTADOR, 9500.,1, true, LocalDate.now()),
            new Produto("482","Carregador Rápido",TypeProduto.PERIFERICO, 85.,0, false, LocalDate.of(2021, 5, 14))
        ));
    }

    public ProdutoService() {
        this.init();
    }

    public void adicionarProduto(Produto produto) {
        this.produtos.add(produto);
    }

    public List<Produto> getProdutos(){
        return this.produtos;
    }

    public Double streamTotalDosProdutos(){
        return produtos.stream().mapToDouble(Produto::getPreco).sum();
    }

    public List<String> streamNomeDosProdutos() {
        return produtos.stream()
                       .map(Produto::getNomeProduto)
                       .toList();
    }

    public List<String> streamFiltroPorNomeDosProdutos(String nomeProduto) {
        return produtos.stream()
                       .map(Produto::getNomeProduto)
                       .filter(s -> s.equalsIgnoreCase(nomeProduto))
                       .toList();
    }

    public List<Produto> streamProdutosPorType(TypeProduto typeProduto) {
        return produtos.stream()
                       .filter(p -> p.getTypeProduto().equals(typeProduto))
                       .toList();
    }

    public List<Produto> streamProdutosPorPreco(Double preco){
        return  produtos.stream()
                        .filter(p -> p.getPreco() >= preco)
                        .toList();
    }


    public List<Produto> streamProdutosPorQuantidade(Double quantidade){
        return produtos.stream()
                       .filter(p -> p.getQuantidade() >= quantidade)
                       .toList();
    }

    public Produto streamProdutosPorId(String id){
        return produtos.stream().filter(p -> Objects.equals(p.getId(), id))
                       .findFirst()
                       .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
    }

    public List<Produto> streamOndenadosPorPreco(){
        return produtos.stream()
                       .sorted(Comparator.comparing(Produto::getPreco))
                       .toList();
    }

    public List<Produto> streamOrdenadosPorPrecoDecrescente() {
        return produtos.stream()
                       .sorted(Comparator.comparing(Produto::getPreco).reversed())
                       .toList();
    }

    public List<Produto> streamOndenadosPorNome(){
        return produtos.stream()
           .sorted(Comparator.comparing(Produto::getNomeProduto, String.CASE_INSENSITIVE_ORDER))
           .toList();
    }

    public List<Produto> streamOndenadosPorNomeDecrescente(){
        return produtos.stream()
                       .sorted(Comparator.comparing(Produto::getNomeProduto).reversed())
                        .toList();
    }

    public List<Produto> streamOndenadosPorType(){
        return produtos.stream().sorted(Comparator.comparing(Produto::getTypeProduto)).toList();
    }

    public List<Produto> streamProdutosPorFaixaDePreco(Double min, Double max) {
        return produtos.stream()
                       .filter(p -> p.getPreco() >= min && p.getPreco() <= max)
                       .toList();
    }

    public boolean streamTodosSaoMaisCarosQue(Double preco) {
        return produtos.stream()
                       .allMatch(p -> p.getPreco() > preco);
    }

    public boolean streamNenhumEsgotado() {
        return produtos.stream()
                       .noneMatch(p -> p.getQuantidade() == 0);
    }

    public Produto streamProdutoMaisBarato() {
        return produtos.stream()
                       .min(Comparator.comparing(Produto::getPreco))
                       .orElseThrow(() -> new EntityNotFoundException("Nenhum produto cadastrado"));
    }

    public Double streamMediaDePreco() {
        return produtos.stream()
                       .mapToDouble(Produto::getPreco)
                       .average()
                       .orElse(0.0);
    }

    public long streamContarProdutosPorTipo(TypeProduto typeProduto) {
        return produtos.stream()
                       .filter(p -> p.getTypeProduto().equals(typeProduto))
                       .count();
    }

    public List<Produto> streamOrdenadosPorTipoENome() {
        return produtos.stream()
                       .sorted(Comparator.comparing(Produto::getTypeProduto)
                                         .thenComparing(Produto::getNomeProduto))
                       .toList();
    }

    public List<Produto> streamTop2MaisCaros() {
        return produtos.stream()
                       .sorted(Comparator.comparing(Produto::getPreco).reversed())
                       .limit(2)
                       .toList();
    }

    public String streamNomesConcatenados() {
        return produtos.stream()
                       .map(Produto::getNomeProduto)
                       .collect(Collectors.joining(", "));
    }

    public List<Produto> stremProdutosAtivos(){
        return produtos.stream().filter(Produto::isActive).toList();
    }

    public Double somaProdutosAtivos(){
        return produtos.stream().filter(Produto::isActive)
                .map(p -> p.getPreco() * p.getQuantidade())
                .reduce(0., Double::sum);
    }

    public List<Produto> streamProdutosPorAno(int ano) {
        return produtos.stream()
                       .filter(p -> p.getDataCadastro().getYear() == ano)
                       .toList();
    }

    public List<Produto> streamProdutosPorMes(Month mes) {
        return produtos.stream()
                       .filter(p -> p.getDataCadastro().getMonth() == mes)
                       .toList();
    }

    public List<Produto> streamProdutosPorPeriodo(LocalDate inicio, LocalDate fim) {
        return produtos.stream()
                       .filter(p -> !p.getDataCadastro().isBefore(inicio)
                                    && !p.getDataCadastro().isAfter(fim))
                       .toList();
    }

    public Produto streamProdutoMaisAntigo() {
        return produtos.stream()
                       .min(Comparator.comparing(Produto::getDataCadastro))
                       .orElseThrow(() -> new EntityNotFoundException("Nenhum produto cadastrado"));
    }

    public boolean streamTemLancamentoHoje() {
        return produtos.stream()
                       .anyMatch(p -> p.getDataCadastro().isEqual(LocalDate.now()));
    }
}