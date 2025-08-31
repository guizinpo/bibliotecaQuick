package br.edu.fateczl.quick;

public class quick {
	public quick() {
		super();
	}
	
	public int[] quickSort(int[] vetor, int inicio, int fim) {
		if(fim > inicio) {
			int posicaoPivoFixo = dividir(vetor, inicio, fim);
			quickSort(vetor, inicio, posicaoPivoFixo - 1);
			quickSort(vetor, posicaoPivoFixo + 1, fim);
		}
		return vetor;
	}
	
	public int dividir(int[] vetor, int inicio, int fim) {
		int esq = inicio + 1;
		int dir = fim;
		int pivo = vetor[inicio];
		
		while(esq <= dir) {
			while(esq <= dir && vetor[esq] <= pivo) {
				esq++;
			}
			while(dir >= esq && vetor[dir] > pivo) {
				dir--;
			}
			if(esq < dir) {
				trocar(vetor, esq, dir);
				esq++;
				dir--;
			}
		}
		trocar(vetor, inicio, dir);
		return dir;
	}
	
	private void trocar(int[] vetor, int i, int j) {
		int aux = vetor[j];
		vetor[j] = vetor[i];
		vetor[i] = aux;
	}
}
