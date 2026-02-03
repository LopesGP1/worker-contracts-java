package application;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import entities.Department;
import entities.HourContract;
import entities.Worker;
import entities.enums.WorkerLevel;

public class Program {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o nome do departamento:");
		String nameDeparment = sc.nextLine();
		Department department = new Department(nameDeparment);
		
		System.out.println("Insira dados do trabalhador:");
		System.out.print("Nome:");
		String name = sc.nextLine();
		
		System.out.println(" =================================");
		System.out.println("| Insira o nivel do trabalhador   |");
		System.out.println("| 1 - JUNIOR                      |");
		System.out.println("| 2 - MID_LEVEL                   |");
		System.out.println("| 3 - SENIOR                      |");
		System.out.println(" =================================");
		System.out.print("Insira o nivel: ");
		int tipoLevel = sc.nextInt();
		
		
		WorkerLevel workerLevel =WorkerLevel.valueOf(selecionarLevel(tipoLevel));
		
		System.out.println("Base Salario: ");
		double baseSalary = sc.nextDouble();
		
		System.out.println("Quantos contratos este trabalhador possui? ");
		int quantiaDeContratos = sc.nextInt();
		//sc.next();
		
		
		Worker trabalhador = new Worker(name, workerLevel, baseSalary, department) ;
		
		for(int i=1;i<= quantiaDeContratos;i++) {
			
			DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			
			System.out.printf("Insira os dados do contrato n# %d%n",i);
			System.out.println("Data (DD/MM/YYYY)");
			String dataEntrada = sc.next();
			LocalDate data = LocalDate.parse(dataEntrada,fmt1);
			System.out.println("Valor por hora: ");
			double ValuePerHour =sc.nextDouble();
			System.out.println("Duração (horas)");
			int duracao = sc.nextInt();
			HourContract contrato = new HourContract(data,ValuePerHour,duracao);
			trabalhador.addContract(contrato);
			}

		
		System.out.println("Insira o mês e o ano para calcular a renda (MM/AAAA):");
		String entradaMesAno = sc.next();
		DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("MM/yyyy");
		YearMonth mesAno = YearMonth.parse(entradaMesAno,fmt2);
		int mes = mesAno.getMonthValue();
		int ano = mesAno.getYear();
		double rendaDoMes = trabalhador.income(mes, ano);
		
		System.out.println(trabalhador.toString());
		System.out.printf("Renda do mês %s : %.2f",mesAno.format(fmt2), rendaDoMes);
		
		sc.close();
		}
	
		public static String selecionarLevel(int tipoLevel) {
		
		
		String workerLevel;
		
		switch(tipoLevel) {
		case(1):
			workerLevel="JUNIOR";
			break;
		case(2):
			workerLevel="MID_LEVEL";
			break;
		case(3):
			workerLevel= "SENIOR";
			break;
		default:
			workerLevel = "";
			System.out.println("Valor inválido");
			break;
		}	
		return workerLevel;
	
}
	
	
		
	}
	


