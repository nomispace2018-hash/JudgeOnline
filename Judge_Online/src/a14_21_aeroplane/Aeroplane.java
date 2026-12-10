package a14_21_aeroplane;

public class Aeroplane {
	public String flightTime(double distance, double speed) {
		
		//variables
		double temps = distance / speed;
		int hores = (int)temps;
		int minuts = (int)((temps - hores) * 60);
		String flight = String.format("%02d:%02d", hores, minuts);
		
		return flight;
	}

}
