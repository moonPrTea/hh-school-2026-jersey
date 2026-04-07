package dev.moon.programming.quotes;

import dev.moon.programming.quotes.controllers.QuoteResource;
import org.eclipse.jetty.ee11.servlet.ServletContextHandler;
import org.eclipse.jetty.ee11.servlet.ServletHolder;
import org.eclipse.jetty.server.Server;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;



public class Main {
    public static void main(String[] args) throws Exception {
        Server server = new Server(8080);

        ServletContextHandler context = new ServletContextHandler("");

        ResourceConfig config = new ResourceConfig();
        config.register(QuoteResource.class);
        config.register(RequestBodyInterceptor.class);
        config.register(org.glassfish.jersey.jackson.JacksonFeature.class);

        ServletContainer servletContainer = new ServletContainer(config);
        ServletHolder servletHolder = new ServletHolder(servletContainer);

        context.addServlet(servletHolder, "/*");

        server.setHandler(context);

        try {
            server.start();
            server.join();
        }
        finally {
            server.destroy();
        }
    }
}

