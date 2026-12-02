package ma.projet.entities;

public class Moto extends Vehicule {

	private int cylindree;

	public Moto(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible,
			int cylindree) {
		super(id, immatriculation, marque, tarifJournalier, disponible);
		this.cylindree = cylindree;
	}

	@Override
	public double calculerCout(int nbJours) {
		// TODO Auto-generated method stub
		return 0;
	}

}
