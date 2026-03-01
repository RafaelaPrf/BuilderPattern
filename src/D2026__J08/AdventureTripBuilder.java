package D2026__J08;

import java.util.List;

public class AdventureTripBuilder implements TripBuilder {

	private TripPackage excursie = new TripPackage("adventure");

	@Override
	public void buildDestinatie(String val) {

		excursie.setDestinatie(val);
	}

	@Override
	public void buildCazare() {

		excursie.setCazare("Cabana");
	}

	@Override
	public void buildTransport(String val) {

		excursie.setTransport(val);
	}

	@Override
	public void buildDurata(int val) {

		excursie.setDurata(val);
	}

	@Override
	public void buildActivitati(List<String> val) {

		excursie.setActivitati(val);
	}

	@Override
	public void buildSpa(String val) {

		excursie.setSpa(null);
	}

	@Override
	public TripPackage getTripPackage() {

		return excursie;
	}
}
