package colecoes;

public class Usuario {

	String nome;
	
	Usuario(String nome) {
		this.nome = nome;
	}
	
	public String toString() { // Ao imprimir do tipo Usu�rio, ir� retornar essa String usando toString() ou u.nome
		return "Meu nome � " + this.nome + ".";
	}

	@Override
	public int hashCode() { // M�todo mais r�pido de compara��o
		return 0;
		//return this.nome.length();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		if (nome == null) {
			if (other.nome != null)
				return false;
		} else if (!nome.equals(other.nome))
			return false;
		return true;
	}
}
