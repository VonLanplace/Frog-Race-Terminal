package view;

import controller.ThreadSapo;

public class Main {

	public static void main(String[] args) {
		int numSapo = 5;
		boolean[] posicao = new boolean[numSapo];

		for (int i = 0; i < 5; i++) {
			posicao[i] = false;
			ThreadSapo sp = new ThreadSapo(i, posicao);
			sp.start();
		}
	}

}
