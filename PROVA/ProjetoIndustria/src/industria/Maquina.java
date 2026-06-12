package industria;

public class Maquina {
	private String nome;
	private String setor;
	private String status; 
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome != null && !nome.trim().isEmpty()) {
			this.nome = nome;
		}
	}
	public String getSetor() {
		return setor;
	}
	public void setSetor(String setor) {
		if(setor != null && !setor.trim().isEmpty()) {
			this.setor = setor;
		}
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		if(status != null && !status.trim().isEmpty()) {
			this.status = status;
		}
	}
	void exibirDados() {
		
		System.out.println("Nome da maquina: " + nome);
		System.out.println("Setor da maquina: " + setor);
		System.out.println("Status da maquina: " + status);
	}
	

}
