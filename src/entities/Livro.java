package entities;

public class Livro {
	
	private String nome;
	private String autor;
	private String sessao;
	private Integer id;
	private Float preco;

	public Livro(String nome,String autor,String sessao, Integer id, Float preco) {
		this.nome = nome; this.autor = autor; this.sessao = sessao;	
		this.id = id; this.preco = preco;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getSessao() {
		return sessao;
	}

	public void setSessao(String sessao) {
		this.sessao = sessao;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Float getPreco() {
		return preco;
	}

	public void setPreco(Float preco) {
		this.preco = preco;
	}
	
	@Override
	public String toString() {
		return "Nome do Livro: " + nome + " Autor: " + autor + " Sessão: " + sessao +
				" Id:" + id + " Preço: R$ %.2f" + preco + "\n";}
	
}
