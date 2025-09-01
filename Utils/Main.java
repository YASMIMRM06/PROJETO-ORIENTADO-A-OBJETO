package Utils;
 import io.javalin.Javalin;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        javalin app = Javalin.create().start(7070);

        app.get("/tads24", ctx -> ctx.result("Hello World"));
        
    }
    
}
