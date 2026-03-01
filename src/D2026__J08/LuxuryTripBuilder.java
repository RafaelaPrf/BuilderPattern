package D2026__J08;

import java.util.List;

public class LuxuryTripBuilder implements TripBuilder {

	private TripPackage excursie = new TripPackage("luxury");

	@Override
	public void buildDestinatie(String val) {

		excursie.setDestinatie(val);
	}

	@Override
	public void buildCazare() {

		excursie.setCazare("Hotel de 5 stele");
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

		excursie.setActivitati(null);
	}

	@Override
	public void buildSpa(String val) {

		excursie.setSpa(val);
	}

	@Override
	public TripPackage getTripPackage() {

		return excursie;
	}
}
