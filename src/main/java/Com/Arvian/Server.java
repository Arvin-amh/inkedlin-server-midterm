package Com.Arvian ;
import Com.Arvian.server.http_handler.*;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Server {
    public static void main(String[] args) {
        try {
            Files.createDirectories(Paths.get("src/main/java/Com/Arvian/server/data"));
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            server.createContext("/users", new UserHandler());
            server.createContext("/follows", new FollowHandler());
            server.createContext("/hashtag", new HashtagHandler());
            server.createContext("/like", new LikeHandler());
            server.createContext("/direct", new MessageHandler());
            server.createContext("/login", new LoginHandler());

            server.start();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}