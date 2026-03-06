package D2026__J08;

import static org.junit.Assert.*;

import org.junit.Test;

public class TestJUnit {

	// verifica daca pentru adventure trip spa este null chiar daca i se paseaza
	// accidental un argument nenul

	@Test
	public void test() {
		AdventureTripBuilder adv = new AdventureTripBuilder();
		adv.buildSpa("spa");
		String s = adv.getTripPackage().getSpa();
		assertEquals(s, null);
	}

}
