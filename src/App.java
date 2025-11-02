public class App {

	public static final String RESET = "\u001B[0m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String ROJO = "\u001B[31m";

    public static void main(String[] args) throws Exception {

		boolean correcto = false;
		double []registros = new double[3];
		double importe = 0;
		int orden = 1, contador = 0;
		String peq = "Pequeño gasto", med = "Gasto medio", gr = "Gasto grande", color = "";

		System.out.print("Introduzca 3 importes gastados (o un nº negativo para terminar): ");
		do {
			try {
				do {
					importe = Double.parseDouble(System.console().readLine());
					if (importe > 0) {
						registros[contador] = importe;
						contador++;
					}
				} while (importe > 0);
				correcto = true;
			}
			catch (NumberFormatException e) {
				System.out.println("Debe introducir un número con 2 decimales separados por un . ");
			}
			catch (Exception e) {
				System.out.println("Ha ocurrido un error inesperado;");
			}
		} while (!correcto);

		System.out.printf("""
					  Nº    Importe(€)    Categoría
					----------------------------------------
						""");
		for (int i = 0; i < contador; i++){
			color = registros[i] < 50 ? VERDE : registros[i] < 200 ? AMARILLO : ROJO;
			String categoria = registros[i] < 50 ? peq : registros[i] < 200 ? med : gr;
			System.out.printf("%s%3d%12.2f€%5s%-8s%s%n", color, orden++, registros[i], "", categoria, RESET);
		}
    }
}
