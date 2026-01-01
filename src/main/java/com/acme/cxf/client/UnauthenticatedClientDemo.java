package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.net.URL;

public class UnauthenticatedClientDemo {
  public static void main(String[] args) throws Exception {
    URL wsdl = new URL("http://localhost:8082/services/hello-secure?wsdl");
    QName qname = new QName("http://api.cxf.acme.com/", "HelloService");
    Service svc = Service.create(wsdl, qname);
    HelloService port = svc.getPort(HelloService.class);

    System.out.println("Appel non authentifié (doit échouer):");
    try {
      System.out.println(port.sayHello("ClientNonAuthentifié"));
    } catch (Exception e) {
      System.out.println("ERREUR ATTENDUE: " + e.getMessage());
    }
  }
}
