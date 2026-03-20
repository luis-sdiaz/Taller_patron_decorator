package webserver;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import game.BattleSimulator;
import game.Enemy;
import game.Hero;
import game.HeroBuilderService;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class GameServer {

    public void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

            server.createContext("/", this::handleIndex);
            server.createContext("/style.css", this::handleCss);
            server.createContext("/app.js", this::handleJs);
            server.createContext("/build", this::handleBuild);

            server.setExecutor(null);
            server.start();

            System.out.println("Servidor iniciado en http://localhost:8080");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleIndex(HttpExchange exchange) throws IOException {
        sendFile(exchange, "web/index.html", "text/html");
    }

    private void handleCss(HttpExchange exchange) throws IOException {
        sendFile(exchange, "web/style.css", "text/css");
    }

    private void handleJs(HttpExchange exchange) throws IOException {
        sendFile(exchange, "web/app.js", "application/javascript");
    }

    private void handleBuild(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        Map<String, String> params = parseQuery(query);

        String name = params.getOrDefault("name", "Héroe");
        boolean sword = Boolean.parseBoolean(params.getOrDefault("sword", "false"));
        boolean armor = Boolean.parseBoolean(params.getOrDefault("armor", "false"));
        boolean power = Boolean.parseBoolean(params.getOrDefault("power", "false"));
        boolean buff = Boolean.parseBoolean(params.getOrDefault("buff", "false"));

        HeroBuilderService builderService = new HeroBuilderService();
        Hero hero = builderService.buildHero(name, sword, armor, power, buff);

        Enemy enemy = new Enemy("Orco oscuro", 90, 18, 12);
        BattleSimulator simulator = new BattleSimulator();
        String response = simulator.simulateBattle(hero, enemy);

        sendText(exchange, response, "application/json");
    }

    private void sendFile(HttpExchange exchange, String filePath, String contentType) throws IOException {
        byte[] content = Files.readAllBytes(Path.of(filePath));
        exchange.getResponseHeaders().set("Content-Type", contentType + "; charset=UTF-8");
        exchange.sendResponseHeaders(200, content.length);

        OutputStream os = exchange.getResponseBody();
        os.write(content);
        os.close();
    }

    private void sendText(HttpExchange exchange, String text, String contentType) throws IOException {
        byte[] content = text.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType + "; charset=UTF-8");
        exchange.sendResponseHeaders(200, content.length);

        OutputStream os = exchange.getResponseBody();
        os.write(content);
        os.close();
    }

    private Map<String, String> parseQuery(String query) {
        Map<String, String> map = new HashMap<>();

        if (query == null || query.isEmpty()) {
            return map;
        }

        String[] pairs = query.split("&");

        for (String pair : pairs) {
            String[] parts = pair.split("=", 2);
            String key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
            String value = parts.length > 1
                    ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
                    : "";
            map.put(key, value);
        }

        return map;
    }
}
