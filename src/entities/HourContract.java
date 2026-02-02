package entities;

import java.time.LocalDate;

public class HourContract {
	private LocalDate data;
	private double valuePerHour;
	private int horas;
	
	public HourContract(){
		
	}

	public HourContract(LocalDate data, double valuePerHour, int horas) {
		this.data = data;
		this.valuePerHour = valuePerHour;
		this.horas = horas;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public double getValuePerHour() {
		return valuePerHour;
	}

	public void setValuePerHour(double valuePerHour) {
		this.valuePerHour = valuePerHour;
	}

	public int getHoras() {
		return horas;
	}

	public void setHoras(int horas) {
		this.horas = horas;
	}
	
	public double totalValorPorHora() {

		return  valuePerHour*horas;
	}

	@Override
	public String toString() {
		return "HourContract [data=" + data + ", valuePerHour=" + valuePerHour + ", horas=" + horas + "]";
	}
	
}
