package examen;
/**
 * @author Raúl González
 * @version v1
 */
public class Fecha {
	/**
	 * Esta variable es la que indica si la fecha es valida mediante el metodo validarFecha
	 */
	public static boolean fechaValida;

	/**
	 * Este metodo comprueba si la fecha introducida es valida o no 
	 * @param anio Indica el año de la fecha introducida
	 * @param mes Indica el mes de la fecha introducida
	 * @param dia Indica el dia de la fecha introducida
	 * @return Devuelve si la fecha es valida o no devolviendo true o false
	 */
	public static boolean validarFecha(int anio, int mes, int dia) {
		/**
		 * Inicia el valor valor de fechaValida en false
		 */
		fechaValida = false;
		/**
		 * Comprueba el si el valor de dias mes y año es valido y le asigna true o false 
		 * dependiendo de si cumple una o otra condicion
		 */
		if ((dia > 0) && (mes > 0) && (anio > 0)) {
			if ((mes <= 12) && (dia <= 31)) {
				if (mes == 2) {
					fechaValida = dia <= 28;
				} else if (mes % 2 == 0) {
					fechaValida = dia <= 30;
				} else {
					fechaValida = dia <= 31;
				}
			}
		}
		return fechaValida;
	}
}