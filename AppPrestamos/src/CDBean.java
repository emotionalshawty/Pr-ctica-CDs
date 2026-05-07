public class CDBean implements Comparable<CDBean> {

    public enum Estado { SIN_CAMBIOS, NUEVO, MODIFICADO }

    private int id;
    private String titulo, autor, genero, prestamo;
    private Estado estado;

    public CDBean(String titulo, String autor, String genero, String prestamo) {
        this(0, titulo, autor, genero, prestamo, Estado.NUEVO);
    }

    public CDBean(int id, String titulo, String autor, String genero, String prestamo, Estado estado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.prestamo = prestamo;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
        marcarModificado();
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) {
        this.autor = autor;
        marcarModificado();
    }

    public String getGenero() { return genero; }
    public void setGenero(String genero) {
        this.genero = genero;
        marcarModificado();
    }

    public String getPrestamo() { return prestamo; }
    public void setPrestamo(String prestamo) {
        this.prestamo = prestamo;
        marcarModificado();
    }

    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }

    private void marcarModificado() {
        if (estado == Estado.SIN_CAMBIOS) {
            estado = Estado.MODIFICADO;
        }
    }

    @Override
    public String toString() {
        return titulo;
    }

    /* Dos titulos son iguales aunque difieran en
     * mayusculas o minusculas */
    @Override
    public int compareTo(CDBean o) {
        String otroTitulo = o.getTitulo();
        return titulo.compareToIgnoreCase(otroTitulo);
    }
}
