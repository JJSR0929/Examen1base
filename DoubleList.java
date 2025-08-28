
package examen;

public class DoubleList {
    
    private DoubleNode head;
    private DoubleNode last;
    
    public DoubleList(){
        
    }
    
    public boolean isEmpty(){
        return head == null && last == null;
        
    }
    
    public void AddFirst(Solicitud data){
        if (isEmpty()){
            head = new DoubleNode(data);
            last=head;
        }else{
            DoubleNode aux = new DoubleNode(data);
            aux.setNext(head);
            head.setPrevious(aux);
            head =aux;
            
        }
    }
    
    public void AddLast(Solicitud data){
        if (isEmpty()){
            last = new DoubleNode(data);
            head = last;
        }else{
            DoubleNode aux = new DoubleNode(data);
            last.setNext(aux);
            aux.setPrevious(last);
            last=aux;
        }
        
    }
    
    @Override
    public String toString(){
        DoubleNode aux = head;
        String text ="";
        while(aux != null){
            text= text + aux.getData().toString() +"\n";
            aux = aux.getNext();
        }
        return text;
    }
    
    public String toStringInv(){
        DoubleNode aux = last;
        String text ="";
        while (aux != null){
            text =text + aux.getData().toString() +"\n";
            aux = aux.getPrevious(); 
        }
        return text;
        
    }
    
    public int Size(){
        int count =0;
        DoubleNode aux = head;
        while (aux != null){
            count ++;
            aux = aux.getNext();
        }
        return count;
    }
    
    public String PorcentajeEstado(String id) {
        
        int total = 0;
        int entregadas = 0;
        int pendientes = 0;
        
        DoubleNode aux= head;
        while (aux != null) {
            Solicitud solicitud =aux.getData();
            if (solicitud.getId().equals(id)) {
                total++;
                if (solicitud.getEstado().equalsIgnoreCase("entregado")) {
                    entregadas++;
                } else if (solicitud.getEstado().equalsIgnoreCase("pendiente")) {
                    pendientes++;
                }
            }
            aux = aux.getNext();
        }
         if (total == 0) 
            return "No se encontraron solicitudes para el usuario con ID: " + id;
         
         double PorceEntregada = (entregadas * 100.0) / total;
         double PorcPendiente = (pendientes * 100.0) / total;
         
         PorceEntregada = Math.round(PorceEntregada * 100.0) / 100.0;
         PorcPendiente = Math.round(PorcPendiente * 100.0) / 100.0;
         
         return "Para el usuario ID " + id +":\n" + "Total solicitudes: "+ total + "\n" +
               "Entregadas: " + entregadas + "(" + PorceEntregada + "%)\n" +"Pendientes: " + pendientes + "(" +
                PorcPendiente + "%)";
        
    }
    
    public String EstadoCodMedi(String codigoMedicamento) {
        DoubleNode aux= head;
        while (aux != null) {
            Solicitud solicitud = aux.getData();
            if (solicitud.getCodigoMedicamento().equals(codigoMedicamento)) {
                return "Solicitud encontrada:\n" + solicitud.toString();
            }
            aux = aux.getNext();
        }
        return "no se encontro ninguna solicitud con el codigo del medicamento: "+ codigoMedicamento;
    }
     public DoubleList SolicitudPendFecha(String fecha) {
        DoubleList sublista = new DoubleList();
        DoubleNode aux = head;
        
        while (aux != null) {
            Solicitud solicitud = aux.getData();
            if (solicitud.getFecha().equals(fecha) && solicitud.getEstado().equalsIgnoreCase("pendiente")) {
                sublista.AddLast(solicitud);
            }
            aux = aux.getNext();
        }
        
        return sublista;
    }
    
    public void EliminarSol2024() {
        DoubleNode aux = head;
        
        while (aux != null) {
            DoubleNode siguiente = aux.getNext();
            Solicitud solicitud =aux.getData();
            
            if (solicitud.getFecha().contains("2024")) {
                if (aux == head) {
                    head = head.getNext();
                    if (head != null) {
                        head.setPrevious(null);
                    }
                    
                } else if (aux == last) {
                    last = last.getPrevious();
                    if (last != null) {
                        last.setNext(null);
                    }
                    
                } else {
                    aux.getPrevious().setNext(aux.getNext());
                    aux.getNext().setPrevious(aux.getPrevious());
                    
                }
            }
            aux = siguiente;
            
        }
    }
    
    public Solicitud getPosition(int k) {
        int cont= 1;
        DoubleNode aux = head;
        while (aux != null && cont < k) {
            aux = aux.getNext();
            cont++;
        }
        if (aux != null) {
            return aux.getData();
        }
        return null;
    }
}
