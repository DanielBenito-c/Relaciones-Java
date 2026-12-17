package relaciones.uso;
class Documento {
    private String contenido;

    public Documento(String contenido) {
        this.contenido = contenido;
    }

    public String getContenido() {
        return this.contenido;
    }
}

class Impresora {
    // Relación de uso: Impresora recibe Documento por parámetro, no lo tiene como atributo
    public void imprimir(Documento doc) {
        System.out.println("Imprimiendo: " + doc.getContenido());
    }
}