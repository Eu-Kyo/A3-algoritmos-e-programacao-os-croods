package src.main.estoque;
public class Produto {
    String nome;
    double preco;
    int id;

    public Produto(){}

    public Produto(String nome, double preco, int id){
        this.nome = nome;
        this.preco = preco;
        this.id = id;
    }
        public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }
    //  codProd = posição do item na sacola, útil para organização; id = posição única do produto conforme foi adicionado, útil para a pesquisa
    public void imprimirID(int codProd){
        System.out.println("ID: "+ id + " | Nome: " + nome + " | Preço:" + preco);
    }

    public void imprimirCod(int codProd){
        System.out.println("COD: "+ codProd + " | Nome: " + nome + " | Preço:" + preco);
    }
}
