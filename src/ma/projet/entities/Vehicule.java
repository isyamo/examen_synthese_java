package ma.projet.entities;

public abstract class Vehicule {

	protected int id;
	protected String immatriculation;
	protected String marque;
	protected double tarifJournalier;
	protected boolean disponible;

	public Vehicule(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible) {

		this.id = id;
		this.immatriculation = immatriculation;
		this.marque = marque;
		this.tarifJournalier = tarifJournalier;
		this.disponible = disponible;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getImmatriculation() {
		return immatriculation;
	}

	public void setImmatriculation(String immatriculation) {
		this.immatriculation = immatriculation;
	}

	public String getMarque() {
		return marque;
	}

	public void setMarque(String marque) {
		this.marque = marque;
	}

	public double getTarifJournalier() {
		return tarifJournalier;
	}

	public void setTarifJournalier(double tarifJournalier) {
		this.tarifJournalier = tarifJournalier;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public abstract double calculerCout(int nbJours);

}
