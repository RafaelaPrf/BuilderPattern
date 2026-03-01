package D2026__J08;

import java.util.List;

public class TripDirector {

	private TripBuilder builder;

	public TripDirector(TripBuilder builder) {
		this.builder = builder;
	}

	public TripPackage buildTrip(String destinatie, String transport, int durata, List<String> activitati, String spa) {
		builder.buildDestinatie(destinatie);
		builder.buildCazare();
		builder.buildTransport(transport);
		builder.buildDurata(durata);
		builder.buildActivitati(activitati);
		builder.buildSpa(spa);

		return builder.getTripPackage();
	}
}
