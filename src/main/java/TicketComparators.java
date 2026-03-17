import java.util.Comparator;
import java.util.List;

public class TicketComparators {

    static final Comparator <Ticket> BY_PRIORITY = Comparator.comparing(Ticket::getPriority);
    static final Comparator <Ticket> BY_CREATED_AT = Comparator.comparing(Ticket::getCreatedAt);
    static final Comparator <Ticket> PRIORITY_CREATED = Comparator.comparing(Ticket::getPriority).thenComparing(Ticket::getCreatedAt);

    public static void sorting (List<Ticket> tickets, String method) {
        switch (method) {
            case "priority" :
            tickets.sort(BY_PRIORITY);
            break;
            case "createdAt" :
            tickets.sort(BY_CREATED_AT);
            break;
            case "priorityCreated":
            tickets.sort(PRIORITY_CREATED);
             break;
            default :{
                 System.out.println("Unknown sorting method: " + method);
        }


    }}}


