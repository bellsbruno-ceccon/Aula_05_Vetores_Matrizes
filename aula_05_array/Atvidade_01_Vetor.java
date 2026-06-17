package aula_05_array;

import java.util.Scanner;

public class Atvidade_01_Vetor {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		int vetor[] = {2, 5, 1, 3, 4, 9, 7, 8, 10, 6};
		int numero, posicao = -1;
		
		System.out.print("Digie o número que você deseja encontrar: ");
		numero = leia.nextInt();
		
		for (int indice = 0; indice < vetor.length; indice++) {
			
			if(vetor[indice] == numero) {
				posicao = indice;
		}
		
	}
		if(posicao != -1) {
			System.out.println("O número " + numero + " está localizado na posição: " + posicao);
		} else {
			System.out.println("O número " + numero + " não foi encontrado!");
		}
		
		leia.close();
		
		}

}
