package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class SecureClientDemo {
  public static void main(String[] args) throws Exception {
    URL wsdl = new URL("http://localhost:8082/services/hello-secure?wsdl");
    QName qname = new QName("http://api.cxf.acme.com/", "HelloService");
    Service svc = Service.create(wsdl, qname);
    HelloService port = svc.getPort(HelloService.class);

    // Configuration WS-Security pour le client
    Map<String, Object> outProps = new HashMap<>();
    outProps.put("action", "UsernameToken");
    outProps.put("user", "student");
    outProps.put("passwordType", "PasswordText");
    outProps.put("passwordCallbackClass", "com.acme.cxf.security.ClientPasswordCallback");

    WSS4JOutInterceptor wssOut = new WSS4JOutInterceptor(outProps);
    Client client = ClientProxy.getClient(port);
    client.getOutInterceptors().add(wssOut);

    System.out.println("Appel sécurisé:");
    System.out.println(port.sayHello("ClientSécurisé"));
    System.out.println(port.findPersonById("P-999").getName());
  }
}
