public class Main {

    public static void main(String[] args) {

        Libro libro1 = new Libro(
                "Harry Potter",
                "J.K. Rowling",
                350,
                200.0);

        Libro libro2 = new Libro(
                "Cien años de soledad",
                "Gabriel García Márquez");

        libro2.setPaginas(496);
        libro2.setPrecio(280);

        libro1.aplicarDescuento(10);
        libro2.aplicarDescuento(20, true);

        System.out.println(" Libro 1 ");
        System.out.println(libro1);

        System.out.println();

        System.out.println("  Libro 2  ");
        System.out.println(libro2);

        System.out.println();

        if (libro1.equals(libro2)) {
            System.out.println("Los libros son iguales.");
        } else {
            System.out.println("Los libros son diferentes.");
        }
    }
}
