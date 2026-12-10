package a14_23_radar;

public class Radar {
	//calcular velocitat
	public float speed(int distanceMeters, int durationSeconds) {
		float velocity = (float)(distanceMeters / 1000.0) / (durationSeconds / 3600.0f);
		return velocity;
	}
	
	//calcular la multa
	public float fine(int distanceMeters, int durationSeconds, int maxSpeed) {
		float velocity = speed(distanceMeters, durationSeconds);
		
		if (velocity > maxSpeed + 1 && velocity <= maxSpeed + 30) {
			return 100;
		} else if (velocity >= maxSpeed + 30 && velocity <= maxSpeed + 50) {
			return 300;
		} else if (velocity >= maxSpeed + 50 && velocity <= maxSpeed + 60) {
			return 400;
		} else if (velocity >= maxSpeed + 60 && velocity <= maxSpeed + 70) {
			return 500;
		} else if (velocity >= maxSpeed + 70) {
			return 600;
		} else {
			return 0;
		}
	}
	
	//calcular la perdida de puntos
	public byte points(int distanceMeters, int durationSeconds, int maxSpeed) {
		float multa = fine(distanceMeters, durationSeconds, maxSpeed);
		
		if (multa == 100) {
			return 0;
		} else if (multa == 300) {
			return 2;
		} else if (multa == 400) {
			return 4;
		} else if (multa == 500 || multa == 600) { //para multas de 500 o 600
			return 6;
		} else {
			return 0;
		}
	}
}
