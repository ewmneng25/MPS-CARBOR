package Model;

public class E_MapadeCalor {
	
	private String bairro;
	private double latitude;
	private double longitude;
	
	public E_MapadeCalor(String bairro, double latitude, double longitude) {
		this.bairro = bairro;
		this.latitude = latitude;
		this.longitude = longitude;
	}

	public String getBairro() {
		return bairro;
	}

	public double getLatitude() {
		return latitude;
	}
	
	public double getLongitude() {
		return longitude;
	}

}
