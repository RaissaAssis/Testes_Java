package colecoes;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Mapa {

	public static void main(String[] args) {
		
		Map<Integer, String> usuarios = new HashMap<>();
		usuarios.put(1, "Roberto"); // Pode ser usado para adicionar ou substituir o valor, por isso n�o funciona com .add
		usuarios.put(1, "Felipe"); // Alterado
		usuarios.put(20, "Lucas");
		usuarios.put(3, "Felipe");
		
		System.out.println(usuarios);
		System.out.println(usuarios.size());
		System.err.println(usuarios.isEmpty());
		
		System.out.println(usuarios.keySet()); // Retorna todas as chaves
		System.out.println(usuarios.values()); // Retorna todos os valores
		System.out.println(usuarios.entrySet()); // Retorna chave e valor
		
		//System.out.println(usuarios.remove(20));
		//System.out.println(usuarios.remove(1, "Felipe"));
		
		System.out.println(usuarios.containsKey(20));
		System.out.println(usuarios.containsValue("Felipe"));
		
		System.out.println(usuarios.get(3));
		
		for (int chave : usuarios.keySet()) {
			System.out.println(chave);
		}
		
		for (String valor : usuarios.values()) {
			System.out.println(valor);
		}
		
		for (Entry<Integer, String> registro : usuarios.entrySet()) {
			System.out.print(registro.getKey() + " -> "); // print sem ln n�o pula linha
			System.out.println(registro.getValue());
		}
	}
}
