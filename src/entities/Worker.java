package entities;

import java.time.LocalDate;
import java.util.ArrayList;

import entities.enums.WorkerLevel;

public class Worker {
	private String name;
	private WorkerLevel level;
	private double baseSalary;
	
	private Department departament;
	private ArrayList<HourContract> contracs;

	public Worker() {
		
	}
	
	
	
	public Worker(String name, WorkerLevel level, double baseSalary, Department departament) {
		this.name = name;
		this.level = level;
		this.baseSalary = baseSalary;
		this.departament = departament;
		contracs = new ArrayList<>();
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

	public double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}
	
	public void addContract(HourContract contract) {
		contracs.add(contract);
	}



	public Department getDepartament() {
		return departament;
	}



	public void setDepartament(Department departament) {
		this.departament = departament;
	}



	public ArrayList<HourContract> getContracs() {
		return contracs;
	}



	public void setContracs(ArrayList<HourContract> contracs) {
		this.contracs = contracs;
	}

	public double income(int mes, int ano) {
		double totalValueContrato = 0;
		for(HourContract contrato : contracs) {
			LocalDate dataContrato= contrato.getData();
			if(mes == dataContrato.getMonthValue() && ano == dataContrato.getYear()) {
				totalValueContrato += contrato.totalValorPorHora();
			}
		}
		return totalValueContrato + baseSalary;
	}

	@Override
	public String toString() {
	    return String.format(
	        "Worker {\n" +
	        "  name: %s\n" +
	        "  level: %s\n" +
	        "  baseSalary: %.2f\n" +
	        "  department: %s\n" +
	        "}",
	        name,
	        level,
	        baseSalary,
	        departament.getName()
	        
	    );
	}

	
	
}
