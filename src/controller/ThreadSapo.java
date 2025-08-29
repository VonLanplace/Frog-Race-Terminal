package controller;

public class ThreadSapo extends Thread {
	int DIST_MAX = 100;
	int JUMP_MAX = 10;
	int id;
	boolean[] posicao;
	String nome;

	public ThreadSapo(int id, boolean[] posicao) {
		this.id = id;
		this.posicao = posicao;
		nome = nomeSapo();
	}

	@Override
	public void run() {
		go();
	}

	private void go() {
		int space = DIST_MAX;
		while (space > 0) {
			int jump = (int) ((Math.random() * (JUMP_MAX + 1)) + 0);
			space -= jump;
			StringBuffer text = new StringBuffer();
			text.append("O Sapão ");
			text.append(nome);
			text.append(" pulou ");
			text.append(jump);
			if (space < 0) {
				for (int i = 0; i < posicao.length; i++) {
					if (!posicao[i]) {
						text.append("m, Chegou em ");
						text.append(i + 1);
						text.append("° lugar!");
						posicao[i] = true;
						System.out.println(text.toString());
						return;
					}
				}
			} else {
				text.append("m, ele está ");
				text.append(space);
				text.append(" metros da Linha de Chegada!");
				System.out.println(text.toString());
			}
		}

	}

	private String nomeSapo() {
		return switch (id) {
		case 0: {
			yield "Safado";
		}
		case 1: {
			yield "Cachorro";
		}
		case 2: {
			yield "Danado";
		}
		case 3: {
			yield "Tarado";
		}
		case 4: {
			yield "Bofeu";
		}
		default: {
			yield "Corno";
		}
		};
	}
}
