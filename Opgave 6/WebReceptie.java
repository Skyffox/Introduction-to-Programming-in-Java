/*
 * WebReceptie.java:
 * Dit is dezelfde receptie als Receptie.java, maar dan als website. De website is
 * alleen bereikbaar vanaf de eigen computer, op http://127.0.0.1:8000.
 */

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

class WebReceptie {
    private static final int POORT = 8000;

    /* De plekken met %s zijn: een melding, de naam van het hotel, de titel en de inhoud. */
    private static final String TEMPLATE =
        "<!DOCTYPE html><html><head><meta charset='utf-8'><title>Hotel systeem</title><style>"
        + "body { margin: auto; max-width: 900px; line-height: 1.6; font-size: 18px; }"
        + ".alert { color: #D8000C; padding: 20px; background-color: #FFBABA; }"
        + ".success { color: #4F8A10; padding: 20px; background-color: #DFF2BF; }"
        + "</style></head><body>"
        + "%s"
        + "<h1>%s &ndash; %s</h1>"
        + "%s"
        + "<br><a href='/'>Status</a> <a href='/checkin'>Check-in</a>"
        + " <a href='/checkUit'>Check-uit</a></body></html>";

    /* Een vraag met een invoerveld, met daarin de vraag en het kleinste toegestane getal. */
    private static final String FORMULIER =
        "%s<br><form method='post'><input type='number' name='quantity' min='%d' required>"
        + "<input type='submit'></form>";

    private final Hotel hotel;
    private final HttpServer server;

    WebReceptie(Hotel hotel) throws IOException {
        this.hotel = hotel;
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), POORT), 0);
        /* Elke pagina heeft een eigen methode, alle andere adressen tonen de status. */
        server.createContext("/", this::toonStatus);
        server.createContext("/checkin", this::checkIn);
        server.createContext("/checkUit", this::checkUit);
    }

    /* Het aantal kamers kan als argument worden meegegeven. */
    public static void main(String[] args) {
        Hotel hotel = null;
        try {
            hotel = Hotel.vanArgumenten(args);
        } catch (IllegalArgumentException e) {
            System.out.println("Ongeldig aantal kamers: " + args[0]);
            System.exit(1);
        }

        try {
            new WebReceptie(hotel).start();
        } catch (IOException e) {
            System.out.println("WebReceptie kan niet starten op poort " + POORT + ": " + e.getMessage());
            System.exit(1);
        }
    }

    public void start() {
        server.start();
        System.out.println("WebReceptie gestart! http://127.0.0.1:" + POORT);
    }

    private void toonStatus(HttpExchange t) throws IOException {
        StringBuilder inhoud = new StringBuilder();
        inhoud.append("Er zijn ").append(hotel.getAantalKamers()).append(" kamers in het hotel.<dl>");

        for (int i = 0; i < hotel.getAantalKamers(); i++) {
            VasteGrootteGroep<Gast> gasten = hotel.getKamer(i).getGasten();
            inhoud.append(String.format("<dt><strong>Kamer %d (maximaal %d gasten)</strong></dt>",
                i, gasten.getCapaciteit()));

            if (gasten.isLeeg()) {
                inhoud.append("<dd>Leeg</dd>");
            }
            for (Gast gast : gasten) {
                inhoud.append("<dd>").append(gast).append("</dd>");
            }
        }
        inhoud.append("</dl>");

        stuurPagina(t, "", "Status", inhoud.toString());
    }

    /* Een GET toont alleen het formulier, een POST is een ingevuld formulier. */
    private void checkIn(HttpExchange t) throws IOException {
        String melding = "";
        if (t.getRequestMethod().equals("POST")) {
            melding = verwerkCheckIn(leesGetal(t));
        }
        stuurPagina(t, melding, "Check-in",
            String.format(FORMULIER, "Aantal mensen dat je wilt inchecken:", 1));
    }

    private String verwerkCheckIn(int aantal) {
        if (aantal < 1) {
            return foutmelding("Dit is geen geldig aantal gasten.");
        }

        try {
            hotel.checkIn(aantal);
            return succesmelding("Groep is succesvol ingecheckt!");
        } catch (GroepPastNietException e) {
            return foutmelding(e.getMessage());
        }
    }

    private void checkUit(HttpExchange t) throws IOException {
        String melding = "";
        if (t.getRequestMethod().equals("POST")) {
            melding = verwerkCheckUit(leesGetal(t));
        }
        stuurPagina(t, melding, "Check-uit",
            String.format(FORMULIER, "Welke kamer wil je uitchecken?", 0));
    }

    private String verwerkCheckUit(int kamernummer) {
        if (kamernummer < 0 || kamernummer >= hotel.getAantalKamers()) {
            return foutmelding("Deze kamer bestaat niet.");
        }
        hotel.checkUit(kamernummer);
        return succesmelding("Kamer is succesvol geleegd!");
    }

    private static String succesmelding(String tekst) {
        return "<div class='success'>" + tekst + "</div>";
    }

    private static String foutmelding(String tekst) {
        return "<div class='alert'>" + tekst + "</div>";
    }

    /* Leest het getal uit een formulier (quantity=3), het resultaat is -1 bij foute invoer. */
    private static int leesGetal(HttpExchange t) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(t.getRequestBody(), StandardCharsets.UTF_8))) {
            String regel = reader.readLine();
            return regel == null ? -1 : Integer.parseInt(regel.substring(regel.indexOf('=') + 1).trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /* Vult de TEMPLATE in en stuurt deze naar de browser. */
    private void stuurPagina(HttpExchange t, String melding, String titel, String inhoud) throws IOException {
        byte[] pagina = String.format(TEMPLATE, melding, hotel, titel, inhoud).getBytes(StandardCharsets.UTF_8);

        t.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
        t.sendResponseHeaders(200, pagina.length);
        try (OutputStream os = t.getResponseBody()) {
            os.write(pagina);
        }
    }
}
