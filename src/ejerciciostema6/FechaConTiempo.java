package ejerciciostema6;

public class FechaConTiempo extends Fecha {

	private int hora;
	private int minutos;
	private int segundos;
	
	public FechaConTiempo(int dia, int mes, int annio, int hora, int minutos, int segundos) {
		super(dia, mes, annio);
		if (comprobarHora(hora, minutos, segundos)== false) {
			this.hora = 22;
			this.minutos = 22;
			this.segundos = 22;
		}else {
			this.hora = hora;
			this.minutos = minutos;
			this.segundos = segundos;
		}

	}
	
	public boolean comprobarHora(int hora, int minutos, int segundos) {
		if (segundos > 59 || hora > 23 || minutos > 59 || segundos < 0 || minutos < 0 || hora < 0 ) {
			return false;
		}
		return true;
	}
	public void implementarHora() {
		hora++;
		if (hora > 23) {
			hora = 0;
		}
	}
	public void implementarMinutos() {
		minutos++;
		if (minutos > 59  ) {
			minutos = 0;
			implementarHora();
		}
	}
	public void implementarSegundos() {
		segundos++;
		if (segundos > 59  ) {
			segundos = 0;
			implementarMinutos();
		}
	}
	

	public int getHora() {
		return hora;
	}

	public void setHora(int hora) {
		this.hora = hora;
	}

	public int getMinutos() {
		return minutos;
	}

	public void setMinutos(int minutos) {
		this.minutos = minutos;
	}

	public int getSegundos() {
		return segundos;
	}

	public void setSegundos(int segundos) {
		this.segundos = segundos;
	}

	@Override
	public String toString() {
		return super.toString() + ":" + hora +":" + minutos+":"+ segundos;
	}
	
	
}
