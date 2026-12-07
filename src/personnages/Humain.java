package personnages;

public class Humain {
	private String nom;
	private String boissonFavorite;
	private int quantiteArgent;
	protected Humain[] memoire = new Humain[30];
	protected int nbConnaissance = 0;

	public String getNom() {
		return nom;
	}

	public int getQuantiteArgent() {
		return quantiteArgent;
	}

	public Humain(String nom, String boissonFavorite, int quantiteArgent) {
		this.nom = nom;
		this.boissonFavorite = boissonFavorite;
		this.quantiteArgent = quantiteArgent;
	}

	protected void parler(String texte) {
		System.out.println("(" + nom + ") - " + texte);
	}

	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + nom + " et j'aime boire du " + boissonFavorite + ".");
	}

	public void boire() {
		parler("Mmmm, un bon verre de " + boissonFavorite + " ! GLOUPS !");
	}

	protected void gagnerArgent(int gain) {
		quantiteArgent += gain;
	}

	protected void perdreArgent(int perte) {
		quantiteArgent -= perte;
		if (quantiteArgent < 0) {
			quantiteArgent = 0;
		}
	}

	public void acheter(String bien, int prix) {
		if (quantiteArgent >= prix) {
			parler("J'ai " + quantiteArgent + " sous en poche. Je vais pouvoir m'offrir " + bien + " à " + prix
					+ " sous");
			perdreArgent(prix);
		} else {
			parler("Je n'ai plus que " + quantiteArgent + " sous en poche. Je ne peux même pas m'offrir " + bien + " à "
					+ prix + " sous.");
		}
	}

	protected void memoriser(Humain humain) {
		if (nbConnaissance < memoire.length) {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		} else {
			for (int i = 0; i < memoire.length - 1; i++) {
				memoire[i] = memoire[i + 1];
			}
			memoire[memoire.length - 1] = humain;
		}
	}

	private void repondre(Humain humain) {
		direBonjour();
		memoriser(humain);
	}

	public void faireConnaissanceAvec(Humain autreHumain) {
		direBonjour();
		autreHumain.repondre(this);
		memoriser(autreHumain);
	}

	public void listerConnaissance() {
		StringBuilder texte = new StringBuilder("Je connais beaucoup de monde dont : ");
		for (int i = 0; i < nbConnaissance; i++) {
			texte.append(memoire[i].getNom());
			if (i < nbConnaissance - 1) {
				texte.append(", ");
			}
		}
		parler(texte.toString());
	}

}
