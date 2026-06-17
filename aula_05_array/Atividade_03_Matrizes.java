package aula_05_array;

public class Atividade_03_Matrizes {

	public static void main(String[] args) {
		
		int matriz[][] = {
				{1, 2, 3},
				{4, 5, 6},
				{7, 8, 9}
		};
	int somaPrincipal = 0;
	int somaSecundaria =0;
	
	System.out.println("Elementos do Diagonal Principal:");
	
	for(int linha = 0; linha < 3; linha++) {
		for(int coluna = 0; coluna < 3; coluna++) {
			
			if(linha == coluna) {
				System.out.print(matriz[linha][coluna] + " ");
				somaPrincipal += matriz[linha][coluna];
			}
		}
		
	}

	System.out.println("\n");
	System.out.println("Elementos do Diagonal Secundário:");
	
	for(int linha = 0; linha <3; linha++) {
		for(int coluna = 0; coluna < 3; coluna++) {
			
			if(linha + coluna == 2) {
				System.out.print(matriz[linha][coluna] + " ");
				somaSecundaria += matriz[linha][coluna];
				
			}
		}
	}
	
	System.out.println("\n");
	System.out.println("Soma dos Elementos da Diagonal Principal:");
	System.out.println(somaPrincipal);
	
	System.out.println("\nSoma dos Elementos da Diagonal Secundária:");
			System.out.println(somaSecundaria);
	}
}