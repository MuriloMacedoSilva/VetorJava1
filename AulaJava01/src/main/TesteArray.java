package main;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import beans.Carro;

public class TesteArray {
	
	static String texto (String j) {
		return JOptionPane.showInputDialog(j);
	}
	
	static int inteiro (String j) {
		return Integer.parseInt(JOptionPane.showInputDialog(j));
	}
	
	static double decimal (String j) {
		return Double.parseDouble(JOptionPane.showInputDialog(j));
	}
	
	public static void main(String args[]) {
		List<Carro> listaCarros = new ArrayList<Carro>();
		
		Carro objCarro = null;
		
		
		do {
			objCarro = new Carro();
			objCarro.setMarca(texto("digite a marca: "));
			objCarro.setModelo(texto("digite o modelo: "));
			objCarro.setDescricao(texto("digite a Descrição: "));
			objCarro.setAno(inteiro("digite o Ano: "));
			objCarro.setValor(decimal("digite o valor: "));
			listaCarros.add(objCarro);
		}while (JOptionPane.showConfirmDialog(null, "Add mais carros?", "Cadastro de carros", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE ) ==0 );
		
		for (Carro c : listaCarros) {
			System.out.println(
					"\n\nMarca: " + c.getMarca() + 
					"\nModelo: " + c.getModelo() +
					"\nDescrição: " + c.getDescricao() +
					"\nAno: " + c.getAno() +
					"\nValor: " + c.getValor()
					);
		}
			
	}

}
