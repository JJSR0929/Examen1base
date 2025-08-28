
package examen;

import javax.swing.JOptionPane;
public class FarmaciaACME {

    
    public static void main(String[] args) {
        DoubleList solicitudes = new DoubleList();
        
         int opcion;
          
       do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "SISTEMA FARMACIA ACME\n" +
                "1. Almacenar nueva solicitud de entrega\n" +
                "2. Mostrar todas las solicitudes\n" +
                "3. Calcular porcentaje de solicitudes por estado para un usuario\n" +
                "4. Mostrar estado de solicitud por código de medicamento\n" +
                "5. Mostrar solicitudes pendientes por fecha\n" +
                "6. Eliminar solicitudes del año 2024\n" +
                "7. Salir\n\n" +
                "Seleccione una opción:"
            ));
            
            switch(opcion){
                
                case 1:
                    int codigo= Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo consecutivo: "));
                    String id = JOptionPane.showInputDialog("Ingrese el ID del usuario: ");
                    String codMed =JOptionPane.showInputDialog("Ingrese el codigo del medicamento: ");
                    String nomMed = JOptionPane.showInputDialog("Ingrese el nombre del medicamento: ");
                    String fecha= JOptionPane.showInputDialog("Ingrese la fecha (dd/mm/aaaa): ");
                    int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad: "));
                    String estado= JOptionPane.showInputDialog("Ingrese el estado (entregado/pemdiente): ");
                    
                    Solicitud nuevaSolicitud = new Solicitud(codigo, id, codMed, nomMed, fecha, cantidad, estado);
                    solicitudes.AddLast(nuevaSolicitud);
                    JOptionPane.showMessageDialog(null, "Solicitud agregada correctamente");
                    break;
                    
                case 2:
                    if (solicitudes.Size() == 0) {
                        JOptionPane.showMessageDialog(null, "No hay solicitudes registradas");
                    } else {
                        JOptionPane.showMessageDialog(null, "LISTA DE SOLICITUDES:\n" + solicitudes.toString());
                    }
                    break;
                    
                case 3:
                    String usuarioId = JOptionPane.showInputDialog("Ingrese el ID del usuario: ");
                    JOptionPane.showMessageDialog(null, solicitudes.PorcentajeEstado(usuarioId));
                    break;
                    
                case 4:
                    String codigoMed = JOptionPane.showInputDialog("Ingrese el código del medicamento: ");
                    JOptionPane.showMessageDialog(null, solicitudes.EstadoCodMedi(codigoMed));
                    break;
                    
                case 5:
                    String fechaConsulta = JOptionPane.showInputDialog("Ingrese la fecha a consultar (dd/mm/aaaa): ");
                    DoubleList pendientes = solicitudes.SolicitudPendFecha(fechaConsulta);
                    if (pendientes.Size() == 0) {
                        JOptionPane.showMessageDialog(null, "No hay solicitudes pendientes para la fecha: " + fechaConsulta);
                    } else {
                        JOptionPane.showMessageDialog(null, "solicitudes pendientes para " + fechaConsulta + ":\n" + pendientes.toString());
                    }
                    break;
                    
                case 6:
                    int cantidadAntes =solicitudes.Size();
                    solicitudes.EliminarSol2024();
                    int cantidadDespues =solicitudes.Size();
                    int eliminadas = cantidadAntes - cantidadDespues;
                    JOptionPane.showMessageDialog(null, "Se eliminaron "+ eliminadas +" solicitudes del año 2024");
                    break;
                    
                case 7:
                    JOptionPane.showMessageDialog(null, "Gracias por usar el sistema de Farmacia ");
                    break;
                    
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida, Intente nuevamente");
            }
                
        } while (opcion != 7);
    }
    
}

