package aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Departamento;
import entities.HoraContrato;
import entities.Trabalhador;
import entities.enums.WorkerLevel;

 

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.print("Entre com o nome de departamento: ");
		String departamentoNome = sc.nextLine();
		System.out.print("Entre os dados do trabalhador: ");
		System.out.print("nome: ");
		String workerNome = sc.nextLine();
		System.out.print("Level: ");
		String workerLevel = sc.nextLine();
		System.out.print("Base salario: ");
		double baseSalario = sc.nextDouble();
		
		Trabalhador trabalhador = new Trabalhador(workerNome, WorkerLevel.valueOf(workerLevel), baseSalario, new Departamento(departamentoNome));
		
		System.out.println("Quantos contratos esse trabalhador tem?");
		int n = sc.nextInt();
		
		for (int i=1; i<=n; i++) {
			System.out.println("Entre com os dados" + i + "contrato:");
			System.out.print("Data (DD/MM/YYYY");
			Date contratoData = sdf.parse(sc.next()); 
			System.out.print("Valor por hora: ");
			double valorPorHora = sc.nextDouble();
			System.out.print("Duração (horas) ");
			int horas = sc.nextInt();
			HoraContrato contrato = new HoraContrato(contratoData, valorPorHora, horas);
			trabalhador.addContrato(contrato);
		}
		
		System.out.println();
		System.out.println("Entre com o mes e anos para calcular o salario (MM/YYYY); ");
		String mesAndAno = sc.next();
		int mes = Integer.parseInt(mesAndAno.substring(0,2));
		int ano = Integer.parseInt(mesAndAno.substring(3));
		System.out.println("Nome:" + trabalhador.getName());
		System.out.println("Departamento: " + trabalhador.getDepartamento().getName());
		System.out.println("Ganho salario " + mesAndAno + " : " + String.format("%.2f", trabalhador.calcular(mes, ano)));
		
		
		
		sc.close();

	}

}
