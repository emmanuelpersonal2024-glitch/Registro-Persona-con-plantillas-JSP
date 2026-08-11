
package modelo;

public class PersonaModelo {
    private String documento;
    private String nombre;

    public PersonaModelo() {
    }

    public PersonaModelo(String documento, String nombre) {
        this.documento = documento;
        this.nombre = nombre;
    }

    // Getters y Setters
    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
