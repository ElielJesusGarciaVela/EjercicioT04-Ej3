public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce un número del 1 al 7: ");
        int num = Integer.parseInt(System.console().readLine());

        System.out.printf("""
                %s
                """, switch (num) {
            case 1 -> "Lunes";
            case 2 -> "Martes";
            case 3 -> "Miércoles";
            case 4 -> "Jueves";
            case 5 -> "Viernes";
            case 6 -> "Sabado";
            case 7 -> "Domingo";
            default -> "Número no dentro del rango";
        });
    }
}
