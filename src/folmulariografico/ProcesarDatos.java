/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package folmulariografico;

/**
 *
 * @author shing
 */
public class ProcesarDatos {
    private String nombre;
    private String apellido;
    private String matricula;
    private String cuatrimestre;
    
    public void capturarDatos(String nombre, String apellido, String matricula, String cuatrimestre){
    this.nombre = nombre; 
    this.apellido = apellido;
    this.matricula = matricula;
    this.cuatrimestre = cuatrimestre;
    }
    
    public String presentarDatos(){
    return "Nombre: " + nombre + 
            "\nApellido: " + apellido +
            "\nMatricula: " + matricula +
            "\nCuatrimestre: " + cuatrimestre;
    }
    
    
    
}
