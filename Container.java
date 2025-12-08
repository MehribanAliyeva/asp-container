import java.util.*;

public class Container {

    private double amount;
    private final List<Container> neighbors = new ArrayList<>();

    public Container(double amount) {
        this.amount = Math.max(amount, 0);
    }

    public double getAmount() {
        return amount;
    }

    public void connectTo(Container other) {
        if (this.neighbors.contains(other)) {
            System.out.println("Already connected");
            return;
        }
        this.neighbors.add(other);
        other.neighbors.add(this);

        List<Container> component = getComponent(this);

    
        double total = 0;
        for (Container c : component) {
            total += c.amount;
        }

        double equalShare = total / component.size();

        for (Container c : component) {
            c.amount = equalShare;
        }
    }

    public void disconnectFrom(Container other) {
        if (!this.neighbors.contains(other)) {
            System.out.println("Not connected.");
            return;
        }

        this.neighbors.remove(other);
        other.neighbors.remove(this);


        List<Container> compA = getComponent(this);
        List<Container> compB = getComponent(other);

        equalizeComponent(compA);
        equalizeComponent(compB);
    }

    private static List<Container> getComponent(Container start) {
        List<Container> comp = new ArrayList<>();
        Queue<Container> q = new LinkedList<>();
        Set<Container> visited = new HashSet<>();

        q.add(start);
        visited.add(start);

        while (!q.isEmpty()) {
            Container c = q.poll();
            comp.add(c);

            for (Container n : c.neighbors) {
                if (!visited.contains(n)) {
                    visited.add(n);
                    q.add(n);
                }
            }
        }

        return comp;
    }

  
    private static void equalizeComponent(List<Container> comp) {
        double total = 0;
        for (Container c : comp) total += c.amount;

        double share = total / comp.size();
        for (Container c : comp) c.amount = share;
    }
    public static void main(String[] args) {

        Container c1 = new Container(10);
        Container c2 = new Container(20);
        Container c3 = new Container(30);

        c1.connectTo(c2);
        c1.connectTo(c3);

        System.out.println("After connecting:");
        System.out.println("c1 = " + c1.getAmount());
        System.out.println("c2 = " + c2.getAmount());
        System.out.println("c3 = " + c3.getAmount());
    

        c1.disconnectFrom(c2);

        System.out.println("\nAfter disconnecting c1 - c2:");
        System.out.println("c1 = " + c1.getAmount());
        System.out.println("c2 = " + c2.getAmount());
        System.out.println("c3 = " + c3.getAmount());
    }
}
