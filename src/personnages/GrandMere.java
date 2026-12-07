package personnages;

import java.util.Random;

public class GrandMere extends Humain {
	private Random random = new Random();
	TypeHumain[] types = TypeHumain.values();

	private enum TypeHumain {
		COMMERCANT("un commerçant"), RONIN("un ronin"), SAMOURAI("un samouraï"), GRAND_MERE("une grand-mère"),
		HABITANT("un habitant");

		private String nom;

		private TypeHumain(String nom) {
			this.nom = nom;
		}

		@Override
		public String toString() {
			return nom;
		}
	}

	public GrandMere(String nom, int quantiteArgent) {
		super(nom, "tisane", quantiteArgent);
		this.memoire = new Humain[5];
	}

	@Override
	protected void memoriser(Humain humain) {
		if (nbConnaissance < memoire.length) {
			memoire[nbConnaissance] = humain;
			nbConnaissance++;
		} else {
			parler("Oh ma tête ! Je ne peux plus retenir le nom d'une personne supplémentaire !");
		}
	}

	private String humainHasard() {
		TypeHumain[] types = TypeHumain.values();
		int indice = random.nextInt(types.length);
		return types[indice].toString();
	}

	public void ragoter() {
		for (int i = 0; i < nbConnaissance; i++) {
			Humain connaissance = memoire[i];
			if (connaissance instanceof Traitre) {
				parler("Je sais que " + connaissance.getNom() + " est un traître. Petit chenapan !");
			} else {
				parler("Je crois que " + connaissance.getNom() + " est " + humainHasard());
			}
		}
	}
}
