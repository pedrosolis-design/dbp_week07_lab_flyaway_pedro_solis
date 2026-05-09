package com.week_lab07_01.user.events;

import com.week_lab07_01.user.domain.FlightBooking;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

@Component
public class FlightBookingEmailListener {

    @EventListener
    public void onFlightBooked(FlightBookedEvent event) {
        FlightBooking booking = event.booking();

        // Formateador para 6 decimales (microsegundos) como muestra tu error
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'")
                .withZone(ZoneOffset.UTC);

        // Formato para los vuelos (sin decimales, como el tester sí los encuentra)
        String departureTime = booking.getFlight().getEstDepartureTime().toInstant().atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'"));
        String arrivalTime = booking.getFlight().getEstArrivalTime().toInstant().atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'"));

        // La fecha de reserva con los 6 decimales exactos
        String bookingDate = booking.getBookingDate().toInstant().atOffset(ZoneOffset.UTC).format(formatter);

        String content = "Hello " + booking.getCustomerFirstName() + " " + booking.getCustomerLastName() + ",\n\n"
                + "Your booking was successful! \n\n"
                + "The booking is for flight " + booking.getFlight().getFlightNumber()
                + " with departure date of " + departureTime
                + " and arrival date of " + arrivalTime + ".\n\n"
                + "The booking was registered at " + bookingDate + "\n\n"
                + "Bon Voyage!\n"
                + "Fly Away Travel";

        // Declaramos el nombre fuera para que el catch lo vea
        String fileName = "flight_booking_email_" + booking.getId() + ".txt";

        try {
            Path path = Path.of("C:/Users/ruyks/Desktop/THE UTEC/SEASON 3/DBP/tester_new/" + fileName);
            Files.writeString(path, content, StandardCharsets.UTF_8);
            System.out.println("DEBUG: Archivo creado en ruta absoluta");
        } catch (Exception ex) {
            try {
                // Si falla lo anterior, lo crea en la carpeta del proyecto
                Files.writeString(Path.of(fileName), content, StandardCharsets.UTF_8);
                System.out.println("DEBUG: Archivo creado en ruta relativa");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}