package D2026__J08;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class TripBuilderGUI extends JFrame {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> destinatieBox;
	private JComboBox<String> transportBox;
	private JComboBox<String> spaBox;

	private JCheckBox drumetieCheck;
	private JCheckBox ciclismCheck;
	private JCheckBox scufundariCheck;

	private JRadioButton adventureRadio;
	private JRadioButton luxuryRadio;

	private JSpinner durataSpinner;

	private JTextArea resultArea;

	public TripBuilderGUI() {
		setTitle("Trip Builder");
		setSize(600, 500);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		add(createInputPanel(), BorderLayout.NORTH);
		add(createResultPanel(), BorderLayout.CENTER);
		add(createBuildButton(), BorderLayout.SOUTH);

	}

	private JPanel createInputPanel() {
		JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));

		destinatieBox = new JComboBox<>(new String[] { "Paris", "Milano", "Bali", "Cairo" });
		transportBox = new JComboBox<>(new String[] { "Avion", "Tren", "Masina" });
		spaBox = new JComboBox<>(new String[] { "Nu", "Pachet premium", "Pachet relaxare" });
		spaBox.setEnabled(false);

		drumetieCheck = new JCheckBox("Drumetie");
		ciclismCheck = new JCheckBox("Ciclism");
		scufundariCheck = new JCheckBox("Scufundari");

		adventureRadio = new JRadioButton("Adventure");
		luxuryRadio = new JRadioButton("Luxury");
		ButtonGroup group = new ButtonGroup();
		group.add(adventureRadio);
		group.add(luxuryRadio);
		adventureRadio.setSelected(true);

		durataSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 30, 1));

		panel.add(new JLabel("Destinatie:"));
		panel.add(destinatieBox);

		panel.add(new JLabel("Transport:"));
		panel.add(transportBox);

		panel.add(new JLabel("Spa:"));
		panel.add(spaBox);

		panel.add(new JLabel("Activitati:"));
		panel.add(new JPanel(new FlowLayout(FlowLayout.LEFT)) {
			{
				add(drumetieCheck);
				add(ciclismCheck);
				add(scufundariCheck);
			}
		});

		panel.add(new JLabel("Tip:"));
		panel.add(new JPanel(new FlowLayout(FlowLayout.LEFT)) {
			{
				add(adventureRadio);
				add(luxuryRadio);
			}
		});

		panel.add(new JLabel("Durata (zile):"));
		panel.add(durataSpinner);

		// am adaugat action listeners astfel incat sa fie enabled optiiunile doar
		// pentru tipul de pachet corect
		adventureRadio.addActionListener(e -> spaBox.setEnabled(false));
		luxuryRadio.addActionListener(e -> spaBox.setEnabled(true));
		adventureRadio.addActionListener(e -> enableChecks(true));
		luxuryRadio.addActionListener(e -> enableChecks(false));

		return panel;
	}

	void enableChecks(boolean flag) {
		drumetieCheck.setEnabled(flag);
		ciclismCheck.setEnabled(flag);
		scufundariCheck.setEnabled(flag);

	}

	private JScrollPane createResultPanel() {
		resultArea = new JTextArea();
		resultArea.setEditable(false);
		return new JScrollPane(resultArea);
	}

	private JButton createBuildButton() {
		JButton button = new JButton("Build Trip");
		button.addActionListener(this::buildTrip);
		return button;
	}

	private void buildTrip(ActionEvent e) {
		TripBuilder builder;

		if (adventureRadio.isSelected()) {
			builder = new AdventureTripBuilder();
		} else {
			builder = new LuxuryTripBuilder();
		}

		List<String> activitati = new ArrayList<>();
		if (drumetieCheck.isSelected())
			activitati.add("drumetie");
		if (ciclismCheck.isSelected())
			activitati.add("ciclism");
		if (scufundariCheck.isSelected())
			activitati.add("scufundari");

		String destinatie = (String) destinatieBox.getSelectedItem();
		String transport = (String) transportBox.getSelectedItem();
		String spa = (String) spaBox.getSelectedItem();
		int durata = (int) durataSpinner.getValue();

		TripDirector director = new TripDirector(builder);
		
		TripPackage trip = director.buildTrip(destinatie, transport, durata, activitati, spa);

		resultArea.setText(trip.toString());
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new TripBuilderGUI().setVisible(true));

	}
}