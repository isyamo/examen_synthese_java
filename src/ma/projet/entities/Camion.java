package ma.projet.entities;

public class Camion extends Vehicule {

	private double charge;

	public Camion(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible,
			double charge) {
		super(id, immatriculation, marque, tarifJournalier, disponible);
		this.charge = charge;
	}

	@Override
	public double calculerCout(int nbJours) {
		// TODO Auto-generated method stub
		return 0;
	}

}
