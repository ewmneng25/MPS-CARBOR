package Controller;

import java.io.IOException;

import Model.E_DataUsuario;
import Model.E_Usuario;

public class C_Login {
	
	private E_Usuario user = new E_Usuario();
	
	public C_Login(String email, String senha) {
		user.setEmail(email);
		user.setSenha(senha);
	}
	public E_DataUsuario dataUsuario = new E_DataUsuario();
	
	public boolean FazerLogin(C_Login cLogin) {
		E_Usuario usuario = cLogin.getUsuario();
		String email = usuario.getEmail();
		String senha = usuario.getSenha();
		boolean logado = dataUsuario.ConsultarDadosUsuario(email, senha);
		if(logado) {
			user.setEmail(email);
			user.setSenha(senha);
			return true;
		}else {
			return false;
		}
	}
	
	public void CriarLogin(String email, String senha) {
		dataUsuario.CriarLogin(email, senha);
	}
	
	public boolean alterarLogin(String email, String senha) throws IOException {
		boolean alterado = dataUsuario.alterarLogin(email, senha);
		if(alterado) {
			return true;
		}else {
			return false;
		}
		
	}
	
	public E_Usuario getUsuario() {
		return user;
	}

}
