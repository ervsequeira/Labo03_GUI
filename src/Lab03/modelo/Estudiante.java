package Lab03.modelo; // Indica el paquete a la que pertenece esta clase

// Declaracion de clase publica Estudiante (plantilla para crear objetos)
public class Estudiante {
    // atributos privados para almacenar los datos del estudiante, encapsulado para que nadie
    // los altere directamente
    private String carnet;
    private String nombre;
    private String carrera;

    public Estudiante(String carnet, String nombre, String carrera) {
        // this.atributo = valor recibido en el parametro;
        this.carnet = carnet;
        this.nombre = nombre;
        this.carrera = carrera;
    }
    // getter publicos para consultar o leer los datos guardados
    public String getCarnet() {
        return carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    // sobreescribe el metodo estandar toString() para formatear la info al imprimirla
    @Override
    public String toString() {
        return carnet + " - " + nombre + " (" + carrera + ")";
    }
}