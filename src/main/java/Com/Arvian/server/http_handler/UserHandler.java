package Com.Arvian.server.http_handler;

import Com.Arvian.server.controllers.UserController;
import Com.Arvian.server.jwt.JwtHandler;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.json.JSONObject;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;

public class UserHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        UserController userController = null;
        try {
            userController = new UserController();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();
        String response = "A response for Users";
        String[] splittedPath = path.split("/");
        switch (method) {
            case "GET":
                if (splittedPath.length == 2) {
                    try {
                        response = userController.getUsers();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                } else if(splittedPath.length == 3) {
                    String userId = splittedPath[2];
                    try {
                        response = userController.getUserById(userId);
                        if (response == null) response = "No-User";
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }else{
                    response = "invalid-voroodi";
                }
                break;
            case "POST":
                InputStream reqBody = exchange.getRequestBody();
                BufferedReader reader = new BufferedReader(new InputStreamReader(reqBody));
                StringBuilder body = new StringBuilder();
                String txt = null;
                while ((txt = reader.readLine()) != null) {
                    body.append(txt);
                }
                reqBody.close();
                String user = body.toString();
                JSONObject jsonObject = new JSONObject(user);
                try {
                    userController.createUser(jsonObject.getString("id"), jsonObject.getString("firstName"), jsonObject.getString("lastName"), jsonObject.getString("password"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Files.createDirectories(Paths.get("src/main/resources/" + jsonObject.getString("id")));
                response = "Done";
                break;
            case "PUT":
                if (splittedPath.length != 3) {
                    response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2])) {
                    response = "user-not-found";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    response = "Done";
                }
                break;
            case "DELETE":
                if (splittedPath.length != 3) {
                    if (splittedPath.length == 2) {
                        try {
                            userController.deleteUsers();
                        } catch (SQLException e) {
                            e.printStackTrace();
                            throw new RuntimeException(e);
                        }
                        response = "Done";
                    } else response = "invalid-voroodi";
                } else if (!userController.containUser(splittedPath[2])) {
                    response = "user-not-found";
                } else if (!splittedPath[2].equals(JwtHandler.ExtractUserAuth.extract(exchange))) {
                    response = "permission-denied";
                } else {
                    try {
                        userController.deleteUser(splittedPath[2]);
                    } catch (SQLException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    }
                    response = "Done";
                }
                break;
        }
        exchange.sendResponseHeaders(200, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}