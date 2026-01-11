package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;

public class AviaSoulsTest {

    @Test
    public void shouldCompareTicketsByPrice() {
        Ticket ticket1 = new Ticket("MOW", "LED", 5000, 10, 12);
        Ticket ticket2 = new Ticket("MOW", "LED", 7000, 10, 12);

        // ticket1 дешевле ticket2, должен вернуть -1
        Assertions.assertEquals(-1, ticket1.compareTo(ticket2));

        // ticket2 дороже ticket1, должен вернуть 1
        Assertions.assertEquals(1, ticket2.compareTo(ticket1));
    }

    @Test
    public void shouldSearchAndSortByPrice() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MOW", "LED", 5000, 10, 12);
        Ticket ticket2 = new Ticket("MOW", "LED", 3000, 10, 12); // Самый дешевый
        Ticket ticket3 = new Ticket("MOW", "LED", 7000, 10, 12);
        Ticket ticket4 = new Ticket("LED", "MOW", 4000, 10, 12); // Другое направление

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {ticket2, ticket1, ticket3}; // 3000, 5000, 7000
        Ticket[] actual = manager.search("MOW", "LED");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldCompareTicketsByTime() {
        Comparator<Ticket> comparator = new TicketTimeComparator();

        // Время полета: 15 - 10 = 5 часов
        Ticket ticket1 = new Ticket("MOW", "LED", 5000, 10, 15);
        // Время полета: 14 - 10 = 4 часа (быстрее)
        Ticket ticket2 = new Ticket("MOW", "LED", 7000, 10, 14);

        // ticket1 дольше ticket2, должен вернуть 1
        Assertions.assertEquals(1, comparator.compare(ticket1, ticket2));
        // ticket2 быстрее ticket1, должен вернуть -1
        Assertions.assertEquals(-1, comparator.compare(ticket2, ticket1));
    }

    @Test
    public void shouldSearchAndSortByTime() {
        AviaSouls manager = new AviaSouls();
        // 5 часов
        Ticket ticket1 = new Ticket("MOW", "LED", 5000, 10, 15);
        // 4 часа (самый быстрый)
        Ticket ticket2 = new Ticket("MOW", "LED", 5000, 10, 14);
        // 7 часов
        Ticket ticket3 = new Ticket("MOW", "LED", 5000, 10, 17);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);

        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket[] expected = {ticket2, ticket1, ticket3}; // 4, 5, 7 часов
        Ticket[] actual = manager.searchAndSortBy("MOW", "LED", comparator);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchOneTicket() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MOW", "LED", 5000, 10, 15);

        manager.add(ticket1);

        Ticket[] expected = {ticket1};
        Ticket[] actual = manager.search("MOW", "LED");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchNoTickets() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("MOW", "LED", 5000, 10, 15);

        manager.add(ticket1);

        Ticket[] expected = {};
        Ticket[] actual = manager.search("LED", "MOW");

        Assertions.assertArrayEquals(expected, actual);
    }
}