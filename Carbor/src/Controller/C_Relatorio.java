package Controller;

import java.util.ArrayList;
import java.util.List;
import Model.E_ListaRegistros;
import Model.E_Registro;
import Model.E_Usuario;

public class C_Relatorio {

	
	private List<E_Registro> listaRegTabela;
	public C_Relatorio(E_Usuario usuario) {
		E_ListaRegistros listaReg = new E_ListaRegistros(usuario);
		listaRegTabela = listaReg.getListRegistros(); 
	}
	public List<Object[]> getLinhasRelatorio(){
		List<Object[]> linhas = new ArrayList();
		for(E_Registro r : listaRegTabela) {
			linhas.add(new Object[] {
					r.ConsultarLocal(),
					r.ConsultarMudas(),
					r.ConsultarTemperatura(),
					r.ConsultarOrcamento()
			});
		}
		
		return linhas;
	}
	
	//Telas em que é utilizada: F_Relatorio
	//Entidades: E_ListaRegistros, E_Registro, E_Usuario

}
