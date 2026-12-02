package ma.projet.entities;

public class Voiture extends Vehicule {

	private int nbPlaces;

	public Voiture(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible,
			int nbPlaces) {
		super(id, immatriculation, marque, tarifJournalier, disponible);
		this.nbPlaces = nbPlaces;
	}

	@Override
	public double calculerCout(int nbJours) {
		// TODO Auto-generated method stub
		return 0;
	}

}
