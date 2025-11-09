package gestionstock;

public class Ordinateur {
	private String marque;
	private String modele;
	private String processeur;
	private int ram; // en Go 
	private int stockage; // en Go 
//constructeur par defaut
	public Ordinateur(String marque, String modele, String processeur , int ram ,int stockage) {
		this.marque = marque;
		this.modele = modele;
		this.processeur = processeur;
		this.ram = ram;
		this.stockage = stockage;
		
	}
//getteur et setteur
	
	public String getMarque() {
		return marque;
	}
	public void setMarque(String marque) {
		this.marque = marque;
	}
	public String getModele() {
		return modele;
	}
	public void setModele(String modele) {
		this.modele = modele;
	}
	public String getProcesseur() {
		return processeur;
	}
	public void setProcesseur(String processeur) {
		this.processeur = processeur;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public int getStockage() {
		return stockage;
	}
	public void setStockage(int stockage) {
		this.stockage = stockage;
	}
	
//Methode afficherInfos()
	public void afficherInfo() {
		System.out.println("Ordinateur :" +marque+ "" +modele+ "" +processeur+ "" +ram+ "Go " +stockage+ "Go");
	}
	

}
