import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Ticket> tickets = new ArrayList<>();
        Ticket t1 = new Ticket( 3, LocalDate.of(2024, 6, 1));
        Ticket t2 = new Ticket(1, LocalDate.of(2024, 6, 2));
        Ticket t3 = new Ticket(2, LocalDate.of(2024, 6, 3));
        tickets.add(t1);
        tickets.add(t2);
        tickets.add(t3);

        System.out.println("Tickets sorted by priority:" + tickets.stream().toList());
        Comparator<Ticket> byPriorityThenTime = new Comparator<>() {
            @Override
            public int compare(Ticket a, Ticket b) {
                int byPriority  = a.getPriority() - b.getPriority();
                if (byPriority!= 0) return byPriority;
                return a.getCreatedAt().compareTo(b.getCreatedAt());
            }
        };

         System.out.println("Tickets sorted by priority:" +
             tickets.stream().sorted(Comparator.comparing(Ticket::getPriority)).toList());
         TicketComparators.sorting(tickets, "priority");

        System.out.println("Sorted by lambda : " + sortLambda(tickets));
    }

    public static List <Ticket> sortLambda (List <Ticket> tickets){
        tickets.sort( (t1, t2) -> {
            int byPriority  = t1.getPriority() - t2.getPriority();
            if (byPriority!= 0) return byPriority;
            return t1.getCreatedAt().compareTo(t2.getCreatedAt());
        });
        return tickets;
    }


}
