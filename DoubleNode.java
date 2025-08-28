
package examen;

public class DoubleNode {
    
    private DoubleNode previous;
    private Solicitud data;
    private DoubleNode next;

    public DoubleNode(Solicitud data) {
        this.data = data;
    }

    public DoubleNode getPrevious() {
        return previous;
    }

    public void setPrevious(DoubleNode previous) {
        this.previous = previous;
    }

    public Solicitud getData() {
        return data;
    }

    public void setData(Solicitud data) {
        this.data = data;
    }

    public DoubleNode getNext() {
        return next;
    }

    public void setNext(DoubleNode next) {
        this.next = next;
    }
    
    
    
}
