package dev.moon.programming.quotes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Provider
public class RequestBodyInterceptor implements ReaderInterceptor {
  private final static Logger LOGGER = LoggerFactory.getLogger(RequestBodyInterceptor.class.getName());

  @Context
  private jakarta.inject.Provider<HttpServletRequest> requestProvider;

  @Override
  public Object aroundReadFrom(ReaderInterceptorContext readerContext) throws IOException, WebApplicationException {
    InputStream inputStream = readerContext.getInputStream();
    byte[] bytesBody = inputStream.readAllBytes();

    if (bytesBody.length > 0) {
      HttpServletRequest request = requestProvider.get();
      String requestMethod = request.getMethod();
      String requestPath = request.getRequestURI();

      LOGGER.info("[{} {}] body={}", requestMethod, requestPath, new String(bytesBody, StandardCharsets.UTF_8));
    }

    readerContext.setInputStream(new ByteArrayInputStream(bytesBody));
    return readerContext.proceed();
  }

}

