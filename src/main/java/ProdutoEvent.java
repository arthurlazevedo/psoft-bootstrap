public class ProdutoEvent {
    private Produto produto;
    private String cupomPromo;

    public ProdutoEvent(Produto produto, String cupomPromo) {
        this.produto = produto;
        this.cupomPromo = cupomPromo;
    }

    public ProdutoEvent(Produto produto) {
        this.produto = produto;
    }

    public Produto getProduto() {
        return this.produto;
    }

    public String getCupomPromo() {
        return this.cupomPromo;
    }
}