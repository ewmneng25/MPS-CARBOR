package Carbor;

import Controller.C_MapadeCalor;
import View.F_Login;

public class Main {

	public static void main(String[] args) {
		C_MapadeCalor cMapaCalor = new C_MapadeCalor();
		F_Login tp = new F_Login(cMapaCalor);
		tp.setMapadeCalor(cMapaCalor);
		tp.setLocationRelativeTo(null);
		tp.setVisible(true);	
	}

}
