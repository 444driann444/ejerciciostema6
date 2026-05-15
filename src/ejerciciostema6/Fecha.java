package ejerciciostema6;

public class Fecha {

	private int dia;
	private int mes;
	private int annio;

	public Fecha(int dia, int mes, int annio) {
		super();
		if (comprobarFecha(dia, mes, annio) == false) {
			this.dia = 8;
			this.mes = 9;
			this.annio = 2006;

		} else {
			this.dia = dia;
			this.mes = mes;
			this.annio = annio;
		}

	}

	public boolean comprobarFecha(int dia, int mes, int annio) {
		if (mes < 1 || mes > 12) {
			return false;
		}

		if (dia < 1 || dia > numeroDeDiasMesAnio(annio, mes)) {
			return false;
		}

		return true;
	}

	public void implemenmtarAnnio() {
		annio = annio + 1;
	}

	public void implemenmtarmes() {
		mes++;
		if (mes == 12) {
			mes = 1;
			annio++;
		}
 
		if (dia > numeroDeDiasMesAnio(mes, annio)) {
			dia = numeroDeDiasMesAnio(mes, annio);
		}
	}

	public void implemenmtarDia() {
		if (annio % 4 == 0) {

			if (dia < 1 || dia > 29) {
			}
		} else if (annio % 4 != 0) {
			if (dia < 1 || dia > 28) {
			}
		}
		dia = dia + 1;
	}

	public static int numeroDeDiasMesAnio(int anio, int mes) {

		switch (mes) {
		case 1, 3, 5, 7, 8, 10, 12:
			return 31;
		case 2:

			if (anio % 4 == 0) {
				return 29;
			} else {
				return 28;
			}
		case 4, 6, 9, 11:
			return 30;
		default:
			return -1;
		}
	}

	public int getDia() {
		return dia;
	}

	public void setDia(int dia) {
		this.dia = dia;
	}

	public int getMes() {
		return mes;
	}

	public void setMes(int mes) {
		this.mes = mes;
	}

	public int getAnnio() {
		return annio;
	}

	public void setAnnio(int annio) {
		this.annio = annio;
	}

	@Override
	public String toString() {
		return  dia + "-" + mes + "-" + annio;
	}

}
