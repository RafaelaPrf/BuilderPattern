package D2026__J08;

import java.util.List;

public class TripPackage {
	private String destinatie;
	private String cazare;
	private String transport;

	private int durata; // zile

	private List<String> activitati;
	private String spa;

	private String tip;

	public TripPackage(String tip) {
		this.tip = tip;
	}

	public void setDestinatie(String destinatie) {
		this.destinatie = destinatie;
	}

	public void setCazare(String cazare) {
		this.cazare = cazare;
	}

	public void setTransport(String transport) {
		this.transport = transport;
	}

	public void setDurata(int durata) {
		this.durata = durata;
	}

	public void setActivitati(List<String> activitati) {
		this.activitati = activitati;
	}

	public void setSpa(String spa) {
		this.spa = spa;
	}

	/**
	 * 
	 * 
	 * @return destinatia
	 */

	public String getDestinatie() {
		return destinatie;
	}

	public String getCazare() {
		return cazare;
	}

	public String getTransport() {
		return transport;
	}

	public int getDurata() {
		return durata;
	}

	public List<String> getActivitati() {
		return activitati;
	}

	public String getSpa() {
		return spa;
	}

	public String getTip() {
		return tip;
	}

	
	//pentru afisare
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("--------------" + "Excursie" + "--------------------- \n");
		sb.append(" Destinatie: ");
		sb.append(destinatie);
		sb.append("\n Cazare: ");
		sb.append(cazare);
		sb.append("\n Transport: ");
		sb.append(transport);
		sb.append("\n Durata (zile): ");
		sb.append(durata);

		if (tip == "adventure") {
			sb.append("\n Activitati: ");
			sb.append(activitati);
		}

		if (tip == "luxury") {
			sb.append("\n Spa: ");
			sb.append(spa);
		}

		return sb.toString();

	}
}