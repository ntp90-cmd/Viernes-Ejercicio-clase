public class Libro {

    private String titulo;
    private String autor;
    private int paginas;
    private double precio;

  
    public Libro(String titulo, String autor, int paginas, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.precio = precio;
    }

  
    public Libro(String titulo, String autor) {
        this(titulo, autor, 0, 0.0);
    }

    
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public double getPrecio() {
        return precio;
    }

  
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

  
    public void aplicarDescuento(int porcentaje) {
        precio -= precio * porcentaje / 100.0;
    }

    
    public void aplicarDescuento(int porcentaje, boolean mostrarMensaje) {
        aplicarDescuento(porcentaje);

        if (mostrarMensaje) {
            System.out.println("Descuento aplicado: " + porcentaje + "%");
        }
    }

    @Override
    public String toString() {
        return "Título: " + titulo +
               "\nAutor: " + autor +
               "\nPáginas: " + paginas +
               "\nPrecio: Q" + precio;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Libro))
            return false;

        Libro otro = (Libro) obj;

        return titulo.equals(otro.titulo)
                && autor.equals(otro.autor)
                && paginas == otro.paginas
                && Double.compare(precio, otro.precio) == 0;
    }

    @Override
    public int hashCode() {
        int resultado = titulo.hashCode();
        resultado = 31 * resultado + autor.hashCode();
        resultado = 31 * resultado + paginas;
        long temp = Double.doubleToLongBits(precio);
        resultado = 31 * resultado + (int) (temp ^ (temp >>> 32));
        return resultado;
    }
}
