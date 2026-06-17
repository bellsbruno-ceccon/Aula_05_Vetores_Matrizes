package aula_05_array;

public class Atividade_02_Vetores {

	public static void main(String[] args) {
		
		int vetor[] = {2, 5, 1, 3, 4, 9, 7, 8, 10, 6};
		
		int soma = 0;
		float media;
		
		System.out.println("Elementos nos índices ímpares:");
		
		for(int indice = 0; indice < vetor.length; indice ++) {
			
			if(indice % 2 != 0) {
				System.out.print(vetor[indice] + " ");
			}
		}
		
		System.out.println("\n");
		
		System.out.println("Elementos pares:");
		
		for(int indice =0; indice <vetor.length; indice ++) {
			
	
			if(vetor[indice] % 2 == 0) {
				System.out.print(vetor[indice] + " ");
			}
			
			soma += vetor[indice];
			
	}
		media = (float) soma / vetor.length;
		
		System.out.println("\n");
		System.out.println("Soma: " + soma);
		System.out.printf("Média: %.2f", media);
		
	}
}


