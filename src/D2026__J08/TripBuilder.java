package D2026__J08;

import java.util.List;

public interface TripBuilder {

	public void buildDestinatie(String val);

	public void buildCazare();

	public void buildTransport(String val);

	public void buildDurata(int val);

	public void buildActivitati(List<String> val);

	public void buildSpa(String val);

	public TripPackage getTripPackage();

}
