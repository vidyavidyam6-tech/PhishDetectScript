import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.TerminalNode;
import com.sun.net.httpserver.*;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Main {

    static boolean checkCondition(
            PhishDetectParser.PredicateContext p,
            Map<String, String> email) {

        String field = p.field().getText();
        String operator = p.operator().getText();
        String value = p.STRING().getText();
        value = value.substring(1, value.length() - 1);

        String emailValue = email.getOrDefault(field, "");

        if (operator.equals("contains"))
            return emailValue.toLowerCase().contains(value.toLowerCase());

        if (operator.equals("equals"))
            return emailValue.equalsIgnoreCase(value);

        if (operator.equals("endswith"))
            return emailValue.toLowerCase().endsWith(value.toLowerCase());

        return false;
    }

    static boolean evaluate(
            PhishDetectParser.ConditionContext condition,
            Map<String, String> email) {

        List<PhishDetectParser.PredicateContext> predicates =
                condition.predicate();

        boolean result = checkCondition(predicates.get(0), email);

        for (int i = 1; i < predicates.size(); i++) {

            boolean next = checkCondition(predicates.get(i), email);
            String operation = condition.logicOp(i - 1).getText();

            if (operation.equals("and"))
                result = result && next;
            else
                result = result || next;
        }

        return result;
    }

    public static void main(String[] args) throws Exception {

        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "9090"));
HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);

        server.createContext("/analyze", exchange -> {

            exchange.getResponseHeaders().set(
                    "Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set(
                    "Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().set(
                    "Access-Control-Allow-Headers", "Content-Type");

            if (exchange.getRequestMethod().equals("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            try {
                String request = new String(
                        exchange.getRequestBody().readAllBytes(),
                        StandardCharsets.UTF_8);

                Map<String, String> email = new HashMap<>();

                for (String pair : request.split("&")) {
                    String[] parts = pair.split("=", 2);

                    if (parts.length == 2) {
                        email.put(
                                URLDecoder.decode(parts[0], "UTF-8"),
                                URLDecoder.decode(parts[1], "UTF-8"));
                    }
                }

                String rules = Files.readString(Path.of("rules.txt"));

                PhishDetectLexer lexer =
                        new PhishDetectLexer(CharStreams.fromString(rules));

                PhishDetectParser parser =
                        new PhishDetectParser(
                                new CommonTokenStream(lexer));

                PhishDetectParser.ProgramContext tree = parser.program();

                List<String> warnings = new ArrayList<>();

                for (int i = 0; i < tree.ruleDefinition().size(); i++) {

                    PhishDetectParser.RuleDefinitionContext rule =
                            tree.ruleDefinition(i);

                    if (evaluate(rule.condition(), email)) {

                        TerminalNode message = rule.STRING();

                        String warning = message.getText();

                        warnings.add(
                                warning.substring(1, warning.length() - 1));
                    }
                }

                String response;

                if (warnings.isEmpty()) {
                    response = "{\"status\":\"Safe\",\"warnings\":[]}";
                } else {
                    StringJoiner items = new StringJoiner(",");

                    for (String warning : warnings) {
                        String escaped = warning
                                .replace("\\", "\\\\")
                                .replace("\"", "\\\"");
                        items.add("\"" + escaped + "\"");
                    }

                    response = "{\"status\":\"Phishing Detected\","
                            + "\"warnings\":[" + items + "]}";
                }

                byte[] output = response.getBytes(StandardCharsets.UTF_8);

                exchange.getResponseHeaders().set(
                        "Content-Type", "application/json");

                exchange.sendResponseHeaders(200, output.length);
                exchange.getResponseBody().write(output);

            } catch (Exception e) {

                byte[] output = "{\"status\":\"Error\",\"warnings\":[]}"
                        .getBytes(StandardCharsets.UTF_8);

                exchange.sendResponseHeaders(500, output.length);
                exchange.getResponseBody().write(output);

                e.printStackTrace();

            } finally {
                exchange.close();
            }
        });

        server.start();

        System.out.println(
                "PhishDetectScript server running at http://localhost:9090");
    }
}
