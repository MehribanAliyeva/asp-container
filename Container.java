import java.util.ArrayList;
import java.util.List;

public class Container{
    List<Container> connectedContainers;
    Double amount;
    Double previousAmount;


    public Container(Double amount) {
        this.amount = amount<0? 0: amount;
        this.connectedContainers = new ArrayList<>();
        this.previousAmount = this.amount;
    }

    public void connectContainer(Container container) {
        this.connectedContainers.add(container);
    }
    public Double getAmount() {
        return this.amount;
    }

    public void addWater(Double amount) {
        if (amount < 0) {
            return;
        }
        this.amount += amount;
    }
    public void connectTo(Container other) {
        if (this.connectedContainers.contains(other)) {
            System.out.println("Containers are already connected.");
            return; 
        }
        double totalAmount = this.amount + other.amount;
        double equalAmount = totalAmount / 2;
        this.previousAmount = this.amount;
        other.previousAmount = other.amount;
        this.amount = equalAmount;
        other.amount = equalAmount;
        this.connectedContainers.add(other);
        other.connectedContainers.add(this);
    }

    public void disconnectFrom(Container other) {
       if (this.connectedContainers.contains(other)) {
           double otherPreviousAmount = other.previousAmount;
           double thisPreviousAmount = this.previousAmount;
            this.amount = thisPreviousAmount;
            other.amount = otherPreviousAmount;
           this.connectedContainers.remove(other);
           other.connectedContainers.remove(this);
       }else{
           System.out.println("Containers are not connected."); 
       } 

    }


    public static void main(String[] args) {
        Container c1 = new Container(10.0);
        Container c2 = new Container(20.0);
        Container c3 = new Container(30.0);
        c1.connectTo(c2);
        c1.connectTo(c3);
        System.out.println("After connecting:");
        System.out.println("Container 1 Amount: " + c1.getAmount()); 
        System.out.println("Container 2 Amount: " + c2.getAmount()); 
        System.out.println("Container 3 Amount: " + c3.getAmount());
        c1.disconnectFrom(c2);
        System.out.println("After disconnecting:");
        System.out.println("Container 1 Amount: " + c1.getAmount()); 
        System.out.println("Container 2 Amount: " + c2.getAmount());
        System.out.println("Container 3 Amount: " + c3.getAmount());

    }
       
}