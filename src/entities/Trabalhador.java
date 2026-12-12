package entities;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import entities.enums.WorkerLevel;

public class Trabalhador {
	
	private String name;
	private WorkerLevel level;
	private double baseSalario;
	
	private Departamento departamento;
	private List<HoraContrato> contratos = new ArrayList<>();
	
	
	public Trabalhador() {
	}


	public Trabalhador(String name, WorkerLevel level, double baseSalario, Departamento departamento) {
		this.name = name;
		this.level = level;
		this.baseSalario = baseSalario;
		this.departamento = departamento;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public WorkerLevel getLevel() {
		return level;
	}


	public void setLevel(WorkerLevel level) {
		this.level = level;
	}


	public double getBaseSalario() {
		return baseSalario;
	}


	public void setBaseSalario(double baseSalario) {
		this.baseSalario = baseSalario;
	}


	public Departamento getDepartamento() {
		return departamento;
	}


	public void setDepartamento(Departamento departamento) {
		this.departamento = departamento;
	}


	public List<HoraContrato> getContratos() {
		return contratos;
	}

	public void addContrato(HoraContrato contrato) {
		contratos.add(contrato);
	}
	
	public void removeContrato(HoraContrato contrato) {
		contratos.remove(contrato);
	}
	
	public double calcular(int ano, int mes) {
		double soma = baseSalario;
		Calendar cal = Calendar.getInstance(); 
		for (HoraContrato c : contratos) {
			cal.setTime(c.getData());
			int c_ano = cal.get(Calendar.YEAR);
			int c_mes = 1 + cal.get(Calendar.MONTH);
			if (ano == c_ano && mes == c_mes) {
				soma += c.totalValor();
			}
			soma += c.totalValor();
		}
		return soma;
	}
	
	
	

}
 